package com.bai2.config;

import com.bai2.entity.Flight;
import com.bai2.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final FlightRepository flightRepository;

    @Override
    public void run(String... args) throws Exception {
        if (flightRepository.count() == 0) {
            Flight flight1 = new Flight();

            flight1.setFlightNumber("VN123");

            flight1.setDepartureTime(LocalDateTime.now().plusDays(2));

            flight1.setAvailableSeats(10);

            flightRepository.save(flight1);


            Flight flight2 = new Flight();
            flight2.setFlightNumber("VN999");
            flight2.setDepartureTime(LocalDateTime.now().plusHours(5));

            flight2.setAvailableSeats(5);

            flightRepository.save(flight2);

            System.out.println("Đã seed dữ liệu Flight");
        }
    }
}