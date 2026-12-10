package tn.esprit.boukarimohamedraed4iet_i4.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);
    private static final long SLOW_METHOD_THRESHOLD_MS = 1_000;

    @Around("execution(* tn.esprit.boukarimohamedraed4iet_i4.Services..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long durationMs = (System.nanoTime() - startTime) / 1_000_000;
            String methodName = joinPoint.getSignature().toShortString();

            log.info("Method {} executed in {} ms", methodName, durationMs);
            if (durationMs > SLOW_METHOD_THRESHOLD_MS) {
                log.warn("Mohamed Raed Slow method detected: {} took {} ms (threshold: {} ms)", methodName, durationMs,
                        SLOW_METHOD_THRESHOLD_MS);
            }
        }
    }
}
