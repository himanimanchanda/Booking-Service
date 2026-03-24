//package com.example.bookingservice.service.impl;
//
//import com.example.bookingservice.dto.BookingRequest;
//import com.example.bookingservice.dto.BookingResponse;
//import com.example.bookingservice.dto.SlotResponse;
//import com.example.bookingservice.entity.Booking;
//import com.example.bookingservice.entity.BookingStatus;
//import com.example.bookingservice.repository.BookingRepository;
//import com.example.bookingservice.security.JWTUtil;
//import com.example.bookingservice.service.BookingService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.springframework.orm.ObjectOptimisticLockingFailureException;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class BookingServiceImpl implements BookingService {
//
//    private final BookingRepository bookingRepository;
//    private  final RedisService redisService;
//    private final JWTUtil jwtUtil;
//
//    @Override
//    @Transactional // Locking ke liye transaction hona must hai
//    public BookingResponse createBooking(BookingRequest request, HttpServletRequest httpRequest)
//    {
//          if(request.getDate().isBefore(LocalDate.now()))
//              throw new RuntimeException("Slot can't be booked for previous date");
//
//        // 1. Token se Patient ID aur Org ID khud nikalna (Thin Controller pattern)
//        Long patientId = getUserIdFromToken(httpRequest);
//
//
//        String slotKey="slot:"+request.getDoctorId()+":"+ request.getDate() + ":" +
//            request.getStartTime()+":"+request.getOrganizationId();
////            System.out.println(slotKey);
//        // 3. Map DTO to Entity using Builder
//        boolean locked= redisService.lockSlot(slotKey);
//
////        host krna
////
//
//        if(!locked){
//            throw new RuntimeException("Slot already locked");
//        }
//
//        try{
//            Thread.sleep(25000);
//            Booking booking = Booking.builder()
//                    .patientId(patientId)
//                    .doctorId(request.getDoctorId())
//                    .organizationId(request.getOrganizationId())
//                    .bookingDate(request.getDate())
//                    .startTime(request.getStartTime())
//                    .endTime(request.getEndTime())
//                    .status(BookingStatus.CONFIRMED)
//                    .createdAt(LocalDateTime.now())
//                    .build();
//
//            // 4. Save to Database with Locking Support
//            Booking savedBooking = bookingRepository.save(booking);
//            redisService.releaseSlot(slotKey);
//            return new BookingResponse(  savedBooking.getId(), "CONFIRMED",
//                    "Appointment successfully booked for " + request.getDate());
//        } catch (Exception e) {
//            redisService.releaseSlot(slotKey);
//            e.printStackTrace();
//            throw new RuntimeException("Booking failed");
//
//        }
//
//    }
//
//    @Override
//    public List<SlotResponse> getBookedSlots(Long orgId, Long doctorId, LocalDate date){
//    List<Booking>bookings=bookingRepository.findByDoctorIdAndOrganizationIdAndBookingDate(doctorId,orgId,date);
//
//    return bookings.stream().map(b->new SlotResponse(doctorId,orgId,date,b.getStartTime(),b.getEndTime()))
//            .toList();
//    }
//
//
//
//    // Token Helper
//    private Long getUserIdFromToken(HttpServletRequest request) {
//        String authHeader = request.getHeader("Authorization");
//        String token = authHeader.substring(7);
//        return Long.valueOf(jwtUtil.validateToken(token).getSubject());
//    }
//}

package com.example.bookingservice.service.impl;
import com.example.bookingservice.dto.BookingRequest;
import com.example.bookingservice.dto.BookingResponse;
import com.example.bookingservice.dto.SlotResponse;
import com.example.bookingservice.entity.Booking;
import com.example.bookingservice.entity.BookingStatus;
import com.example.bookingservice.repository.BookingRepository;
import com.example.bookingservice.security.JWTUtil;
import com.example.bookingservice.service.BookingService;
import com.example.bookingservice.service.impl.RedisService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RedisService redisService;
    private final JWTUtil jwtUtil;

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request, HttpServletRequest httpRequest) {

        if (request.getDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Slot can't be booked for previous date");
        }


        Long patientId = (Long)httpRequest.getAttribute("userId");


        String slotKey = "slot:" + request.getDoctorId() + ":" + request.getDate() + ":"
                + request.getStartTime() + ":" + request.getOrganizationId();


        boolean locked = redisService.lockSlot(slotKey);

        if (!locked) {
            throw new RuntimeException("Slot already locked");
        }

        try {
            // Simulate some processing delay
            Thread.sleep(15000);

            Booking booking = Booking.builder()
                    .patientId(patientId)
                    .doctorId(request.getDoctorId())
                    .organizationId(request.getOrganizationId())
                    .bookingDate(request.getDate())
                    .startTime(request.getStartTime())
                    .endTime(request.getEndTime())
                    .status(BookingStatus.CONFIRMED)
                    .createdAt(LocalDateTime.now())
                    .build();

            // 4️⃣ Save booking to DB
            Booking savedBooking = bookingRepository.save(booking);

            // 5️⃣ Release Redis lock
            redisService.releaseSlot(slotKey);

            return new BookingResponse(savedBooking.getId(), "CONFIRMED",
                    "Appointment successfully booked for " + request.getDate());

        } catch (Exception e) {
            redisService.releaseSlot(slotKey);
            e.printStackTrace();
            throw new RuntimeException("Booking failed");
        }
    }

    @Override
    public List<SlotResponse> getBookedSlots(Long orgId, Long doctorId, LocalDate date) {
        List<Booking> bookings = bookingRepository.findByDoctorIdAndOrganizationIdAndBookingDate(doctorId, orgId, date);

        return bookings.stream()
                .map(b -> new SlotResponse(doctorId, orgId, date, b.getStartTime(), b.getEndTime()))
                .toList();
    }

}
