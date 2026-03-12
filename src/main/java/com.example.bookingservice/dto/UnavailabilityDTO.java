package com.example.bookingservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
public class UnavailabilityDTO {
    private Long id;

    private Long doctorId;

    private Long organizationId;

    private DayOfWeek dayOfWeek;

    private LocalTime startTime;

    private LocalTime endTime;

    private Boolean active;

    private String reason;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
