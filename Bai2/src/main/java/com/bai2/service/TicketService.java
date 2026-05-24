package com.bai2.service;

import com.bai2.entity.Flight;
import com.bai2.entity.Ticket;
import com.bai2.exception.ResourceNotFoundException;
import com.bai2.repository.FlightRepository;
import com.bai2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    public Ticket bookTicket(String flightNumber, String passengerName) {

        Flight flight = flightRepository.findByFlightNumber(flightNumber).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chuyến bay"));

        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("Chuyến bay đã hết chỗ");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1
        );

        flightRepository.save(flight);

        Ticket ticket = new Ticket();
        ticket.setPassengerName(passengerName);
        ticket.setFlightId(flight.getId());
        ticket.setStatus("BOOKED");

        return ticketRepository.save(ticket);
    }

    public String cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy vé"));

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);

        return "Hủy vé thành công";
    }
}