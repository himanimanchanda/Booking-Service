package com.example.bookingservice.dto;
import lombok.Getter;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
public class AvailabilityDTO {
    private Long id;

    private Long doctorId;

    private Long organizationId;

    private DayOfWeek dayOfWeek;

    private LocalTime startTime;

    private LocalTime endTime;

    private Integer slotDurationMin;

    private Boolean active;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
