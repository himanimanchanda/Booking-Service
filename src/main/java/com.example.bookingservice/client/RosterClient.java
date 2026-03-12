package com.example.bookingservice.client;

import com.example.bookingservice.dto.SlotResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(name ="roster-service",url = "http://localhost:8081")
public interface RosterClient {
@GetMapping("/api/roster/organization/{orgId}/doctor/{docId}/Slots")
List<SlotResponse> getDoctorSlots(
        @PathVariable Long orgId,
        @PathVariable Long docId,

        
        @RequestParam
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate date
);

}
