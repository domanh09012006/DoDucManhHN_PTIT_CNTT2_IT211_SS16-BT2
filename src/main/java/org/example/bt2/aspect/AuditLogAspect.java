package org.example.bt2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditLogAspect {

    @After("execution(* org.example.bt2.controller.EmployeeController.*(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();

        String username = "Anonymous";
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            username = SecurityContextHolder.getContext().getAuthentication().getName();
        }

        LocalDateTime timestamp = LocalDateTime.now();

        System.out.printf("[AUDIT LOG] Tài khoản '%s' đã gọi hàm '%s' vào lúc %s%n",
                username, methodName, timestamp);
    }
}