public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply (int a, int b) {
        return a * b;
    }

    public int divide (int a, int b) {
        if (b == 0) {
            System.out.println("Złapano wyjątek. Dzielenie przez zero nie jest możliwe!");
            throw new ArithmeticException("Do not divide by zero...");
        }
        return a / b;
    }

    public double power (double a, double b) {return Math.pow(a, b);}
}
