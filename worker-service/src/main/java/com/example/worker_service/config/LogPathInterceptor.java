package com.example.worker_service.config;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LogPathInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(HttpServletRequest request,
      HttpServletResponse response,
      Object handler) {
    if (handler instanceof HandlerMethod hm) {
      String className = hm.getBeanType().getSimpleName();
      String packageName = hm.getBeanType().getPackageName();
      String layer = resolveLayer(packageName);
      // Sets e.g. "controller/OrderController"
      MDC.put("logPath", layer + "/" + className);
    }
    return true;
  }

  @Override
  public void afterCompletion(HttpServletRequest request,
      HttpServletResponse response,
      Object handler, Exception ex) {
    MDC.remove("logPath");
  }

  private String resolveLayer(String pkg) {
    if (pkg.contains("controller"))
      return "controller";
    if (pkg.contains("service"))
      return "service";
    if (pkg.contains("repository"))
      return "repository";
    return "other";
  }
}
