package com.example.worker_service.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

/**
 * Interceptor is for Service based classes to create proper log files
 */
@Aspect
@Component
public class LogPathAspect {

  // Fires for every method in every @Service class
  @Around("within(@org.springframework.stereotype.Service *)")
  public Object setServiceLogPath(ProceedingJoinPoint pjp) throws Throwable {
    String className = pjp.getTarget().getClass().getSimpleName();
    MDC.put("logPath", "service/" + className);
    try {
      return pjp.proceed();
    } finally {
      MDC.remove("logPath");
    }
  }
}
