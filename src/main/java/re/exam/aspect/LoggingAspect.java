package re.exam.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    // Bước 1: @Before — log tên method + tham số (Controller)
    @Before("execution(* re.exam.controller.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        log.info("[BEFORE] Method: {} | Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    // Bước 2: @AfterReturning — log tên method + kết quả trả về (Service)
    @AfterReturning(pointcut = "execution(* re.exam.service.*.*(..))", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("[AFTER RETURNING] Method: {} | Result: {}",
                joinPoint.getSignature().getName(), result);
    }

    // Bước 3: @Around — đo thời gian thực thi (Controller)
    @Around("execution(* re.exam.controller.*.*(..))")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long duration = System.currentTimeMillis() - start;
        log.info("[AROUND] Method: {} | Execution time: {} ms",
                joinPoint.getSignature().getName(), duration);
        return result;
    }
}
