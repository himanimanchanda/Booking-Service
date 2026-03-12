package com.example.bookingservice.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class BookingRequest {
    private Long patientId;
    private Long doctorId;
    private Long organizationId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
}