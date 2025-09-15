package org.example.ra.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.example.ra.model.Room;
import org.example.ra.repo.RoomRepository;
import org.example.ra.service.RoomService;
import org.example.ra.service.respond.APIDataRespond;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Slf4j
@Service
public class RoomServiceImpl implements RoomService {
    @Autowired
    private RoomRepository roomRepository;

    public Page<Room> roomList(int page, int size) {
        return roomRepository.findAll(PageRequest.of(page, size));
    }

    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    @Override
    public APIDataRespond<Void> deleteRoom(Long id) {
        findRoomById(id).orElseThrow(() -> new EntityNotFoundException("Room not found"));
        roomRepository.deleteById(id);
        return new APIDataRespond<>(true, "Delete complex", null, null, HttpStatus.NO_CONTENT);
    }

    @Override
    public APIDataRespond<Room> updateRoom(Long id, Room room) {
        Room updateRoom = roomRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Room not found"));


        if (roomRepository.existsByRoomNumber(room.getRoomNumber())) {
            throw new RuntimeException("Room already exists");
        } else {
            updateRoom.setRoomNumber(room.getRoomNumber());
            updateRoom.setType(room.getType());
            updateRoom.setPrice(room.getPrice());
            updateRoom.setCapacity(room.getCapacity());
            updateRoom.setStatus(room.getStatus());
            updateRoom.setImage(room.getImage());
            roomRepository.save(updateRoom);
            return new APIDataRespond<>(true, "Update complex", updateRoom, null, HttpStatus.OK);

        }
    }

    @Override
    public Optional<Room> findRoomById(Long id) {
        return roomRepository.findById(id);
    }


}
