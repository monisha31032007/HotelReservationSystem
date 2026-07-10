package com.monisha.hotelreservationsystem.config;

import com.monisha.hotelreservationsystem.model.Room;
import com.monisha.hotelreservationsystem.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final RoomRepository roomRepository;

    public DataLoader(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public void run(String... args) {

        if (roomRepository.count() == 0) {

            roomRepository.save(new Room(101, "Standard", 1500, true));
            roomRepository.save(new Room(102, "Deluxe", 2500, true));
            roomRepository.save(new Room(103, "Suite", 5000, false));
            roomRepository.save(new Room(104, "Standard", 1500, true));
            roomRepository.save(new Room(105, "Deluxe", 2500, false));

        }

    }
}