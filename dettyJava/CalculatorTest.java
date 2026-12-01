import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    @Test
    public void testAddition() {

        Calculator calc = new Calculator();

        int result = calc.add(3, 4);

        int expected = 7;

        assertEquals(expected, result);
    }

    @Test
    public void testSubtraction() {

        Calculator calc = new Calculator();

        int result = calc.subtract(10, 4);

        int expected = 6;

        assertEquals(expected, result);
    }

    @Test
    public void testDivision() {

        Calculator calc = new Calculator();

        int result = calc.divide(10, 2);

        int expected = 5;

        assertEquals(expected, result);
    }

    @Test
    public void testDivisionByZero() {

        Calculator calc = new Calculator();

        assertThrows(ArithmeticException.class, () -> {
            calc.divide(10, 0);
        });
    }
}