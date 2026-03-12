package com.example.bookingservice.controller;

import com.example.bookingservice.client.RosterClient;
import com.example.bookingservice.dto.BookingRequest;
import com.example.bookingservice.dto.BookingResponse;
import com.example.bookingservice.dto.SlotResponse;
import com.example.bookingservice.service.BookingService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/api/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final RosterClient rosterClient;

    @PostMapping("/book")
    public ResponseEntity<BookingResponse> book(@RequestBody BookingRequest request, HttpServletRequest httpRequest) {
        return ResponseEntity.ok(bookingService.createBooking(request, httpRequest));
    }

    @GetMapping("/booked-slots")
    public List<SlotResponse> getDoctorBooking(
            @RequestParam Long orgId,
            @RequestParam Long doctorId,
            @RequestParam  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){

            return bookingService.getBookedSlots(orgId,doctorId,date);
    }


}
