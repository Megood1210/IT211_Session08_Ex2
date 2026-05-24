package com.bai2.controller;

import com.bai2.dto.BookTicketRequest;
import com.bai2.entity.Ticket;
import com.bai2.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<?> bookTicket(@RequestBody BookTicketRequest request) {
        if (request.getPassengerName() == null || request.getPassengerName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Tên hành khách không được để trống");
        }

        Ticket ticket = ticketService.bookTicket(request.getFlightNumber(), request.getPassengerName());

        return ResponseEntity.ok(ticket);
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<?> cancelTicket(@PathVariable Long ticketId) {
        String result = ticketService.cancelTicket(ticketId);

        return ResponseEntity.ok(result);
    }
}