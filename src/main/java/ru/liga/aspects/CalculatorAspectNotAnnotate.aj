package aspects;

public aspect CalculatorAspectNotAnnotate {

    pointcut callCalculate(double a, double b, String operation) :
        execution(double ru.liga.service.CalculatorService.calculate(double, double, String)) &&
        args(a, b, operation);

    before(double a, double b, String operation) : callCalculate(a, b, operation) {
        System.out.println("[Before Not Annotate] Calling calculate with args: " + a + ", " + b + ", op=" + operation);
    }

    after(double a, double b, String operation) returning(double result) : callCalculate(a, b, operation) {
        System.out.println("[AfterReturning Not Annotate] Result of calculate = " + result);
    }

    after(double a, double b, String operation) throwing(Exception ex) : callCalculate(a, b, operation) {
        System.out.println("[AfterThrowing Not Annotate] Exception in calculate: " + ex);
    }
}