import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
public class CalculatorTests {

    private Calculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void shouldReturnSumOfTwoNumbers() {
        int result = calculator.add(2, 3);
        assertEquals(5, result);
    }

    @Test
    public void shouldReturnDifferenceOfTwoNumbers() {
        int result = calculator.subtract(5, 3);
        assertEquals(2, result);
    }

    @Test
    public void shouldReturnMultiplicationOfTwoNumbers() {
        int result = calculator.multiply(5, 3);
        assertEquals(15, result);
    }

    @Test
    public void shouldReturnDivisionOfTwoNumbers() {
        int result = calculator.divide(16, 4);
        assertEquals(4, result);
    }

    @Test
    public void shouldThrowExceptionWhenDividingByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    public void shouldReturnPowerOfTwoNumbers() {
        double result = calculator.power(5, 3);
        assertEquals(125, result);
    }
}
