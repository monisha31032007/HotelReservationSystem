package com.monisha.hotelreservationsystem.controller;

import com.monisha.hotelreservationsystem.model.Room;
import com.monisha.hotelreservationsystem.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private RoomService roomService;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("rooms", roomService.getAllRooms());

        return "index";
    }
}