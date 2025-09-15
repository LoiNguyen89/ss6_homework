package org.example.ra.controller;

import jakarta.validation.Valid;
import org.example.ra.model.Room;
import org.example.ra.service.RoomService;
import org.example.ra.service.respond.APIDataRespond;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    @Autowired
    private RoomService roomService;

    @PostMapping
    public ResponseEntity<Room> createRoom(@Valid @RequestBody Room room) {
        return ResponseEntity.ok(roomService.createRoom(room));
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIDataRespond<Room>> updateRoom(@PathVariable Long id, @Valid @RequestBody Room room) {


        APIDataRespond<Room> updateRoom = roomService.updateRoom(id, room);
        return ResponseEntity.ok(updateRoom);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        APIDataRespond<Void> deleteRoom = roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }
}
