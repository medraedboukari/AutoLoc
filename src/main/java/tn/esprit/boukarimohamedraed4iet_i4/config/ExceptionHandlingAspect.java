package tn.esprit.boukarimohamedraed4iet_i4.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger log = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.boukarimohamedraed4iet_i4.Services..*(..))",
            throwing = "exception")
    public void logServiceException(JoinPoint joinPoint, Throwable exception) {
        log.error("Exception in service method {}: {}", joinPoint.getSignature().toShortString(),
                exception.getMessage(), exception);
    }
}
