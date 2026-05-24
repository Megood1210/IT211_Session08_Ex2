package com.bai2.aspect;

import com.bai2.entity.ErrorLog;
import com.bai2.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class FailureLoggingAspect {
    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(pointcut = "execution(* com.bai2.service..*(..))", throwing = "ex")
    public void logError(JoinPoint joinPoint, Exception ex) {
        ErrorLog log = new ErrorLog();

        log.setTimestamp(LocalDateTime.now());

        log.setMethodName(joinPoint.getSignature().getName());

        log.setExceptionMessage(ex.getMessage());

        errorLogRepository.save(log);

        System.out.println("Đã lưu log lỗi vào DB");
    }
}