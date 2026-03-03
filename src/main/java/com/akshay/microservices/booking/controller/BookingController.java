package com.akshay.microservices.booking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {

    @GetMapping("/book")
    public String book() {

        System.out.println("service=booking called=auth");
        System.out.println("service=booking called=payment");

        return "Booking successful";
    }
}