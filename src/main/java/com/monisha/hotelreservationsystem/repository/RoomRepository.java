package com.monisha.hotelreservationsystem.repository;

import com.monisha.hotelreservationsystem.model.Booking;
import com.monisha.hotelreservationsystem.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> {

}