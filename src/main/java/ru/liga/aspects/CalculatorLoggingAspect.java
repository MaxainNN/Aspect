package ru.liga.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class CalculatorLoggingAspect {

    @Before("execution(* ru.liga.service.CalculatorService.calculate(..))")
    public void logCalculateMethod(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        System.out.println("[Aspect] Call calculate with args: " +
                java.util.Arrays.toString(args));
    }

    @Before("execution(* ru.liga.service.CalculatorService.calculate(..))")
    public void beforeCalculate(JoinPoint joinPoint) {
        System.out.println("[Before] Prepare call calculate...");
    }

    @AfterThrowing(
            pointcut = "execution(* ru.liga.service.CalculatorService.divide(..))",
            throwing = "ex"
    )
    public void afterThrowingDivide(ArithmeticException ex) {
        System.out.println("[AfterThrowing] Error while division: " + ex.getMessage());
    }

    @Around("execution(* ru.liga.service.CalculatorService.calculate(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.nanoTime();

        try {
            Object result = joinPoint.proceed();
            return result;
        } finally {
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            System.out.println("[Around] Time execution method calculate: " +
                    duration + " nanosec (" + (duration / 1_000_000.0) + " ms)");
        }
    }
}
