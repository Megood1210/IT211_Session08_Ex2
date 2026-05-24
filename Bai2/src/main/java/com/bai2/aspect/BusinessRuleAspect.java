package com.bai2.aspect;

import com.bai2.entity.Flight;
import com.bai2.entity.Ticket;
import com.bai2.exception.ResourceNotFoundException;
import com.bai2.repository.FlightRepository;
import com.bai2.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class BusinessRuleAspect {
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before("execution(* com.bai2.service.TicketService.cancelTicket(..))")
    public void validateCancelRule(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();

        Long ticketId = (Long) args[0];

        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy vé"));

        Flight flight = flightRepository.findById(ticket.getFlightId()).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy chuyến bay"));

        long hoursUntilFlight = Duration.between(LocalDateTime.now(), flight.getDepartureTime()).toHours();

        if (hoursUntilFlight < 24) {
            throw new RuntimeException("Không thể hủy vé trước giờ bay dưới 24 tiếng");
        }
    }
}