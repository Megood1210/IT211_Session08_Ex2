package com.bai2.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class DataSanitizationAspect {
    @Around("execution(* com.bai2.service.TicketService.bookTicket(..))")
    public Object sanitizeInput(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        Object[] args = joinPoint.getArgs();

        // args[0] = flightNumber
        // args[1] = passengerName

        if (args[1] != null && args[1] instanceof String) {
            String passengerName = (String) args[1];

            passengerName = passengerName.trim().replaceAll("\\s+", " ").toUpperCase();

            args[1] = passengerName;
        }

        return joinPoint.proceed(args);
    }
}