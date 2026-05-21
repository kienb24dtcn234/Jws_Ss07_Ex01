package re.exam.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {

    // Pointcut: TẤT CẢ phương thức trong gói com.bank.digital.transaction.service..*
    @Around("execution(* com.bank.digital.transaction.service..*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = null;
        try {
            // gọi method gốc
            result = joinPoint.proceed();
            return result;
        } finally {
            long end = System.currentTimeMillis();
            long duration = end - start;

            String methodName = joinPoint.getSignature().toShortString();
            System.out.println("LOG: " + methodName + " chạy trong " + duration + "ms");
        }
    }
}
