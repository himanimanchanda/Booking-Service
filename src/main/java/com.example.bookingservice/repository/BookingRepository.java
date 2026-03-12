package com.example.bookingservice.repository;


import com.example.bookingservice.dto.SlotResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookingservice.entity.Booking;
import com.example.bookingservice.entity.BookingStatus;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Check if slot is already taken
    boolean existsByDoctorIdAndBookingDateAndStartTimeAndStatus(
            Long doctorId, LocalDate date, LocalTime startTime, BookingStatus status);

    List<Booking> findByDoctorIdAndOrganizationIdAndBookingDate(Long doctorId,Long orgId,LocalDate bookingDate);
}