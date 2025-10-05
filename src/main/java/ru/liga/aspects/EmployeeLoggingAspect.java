package ru.liga.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class EmployeeLoggingAspect {

    @Before("execution(ru.liga.model.Employee.new(..))")
    public void logEmployeeConstructor(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        if (args.length == 0) {
            System.out.println("[Constructor] Create Employee with default constructor");
        } else {
            System.out.println("[Constructor] Create Employee with parameters: " +
                    java.util.Arrays.toString(args));
        }
    }

    @AfterReturning(
            pointcut = "execution(* ru.liga.model.Employee.getName())",
            returning = "result"
    )
    public void afterReturningGetName(JoinPoint joinPoint, Object result) {
        System.out.println("[AfterReturning] getName() return: '" + result + "'");
    }
}
