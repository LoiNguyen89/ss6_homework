package org.example.ra.service;

import org.example.ra.model.Room;
import org.example.ra.service.respond.APIDataRespond;

import java.util.Optional;

public interface RoomService {
    Room createRoom(Room room);

    APIDataRespond<Void> deleteRoom(Long id);

    APIDataRespond<Room> updateRoom(Long id ,Room room);

    Optional<Room> findRoomById(Long id);

}
