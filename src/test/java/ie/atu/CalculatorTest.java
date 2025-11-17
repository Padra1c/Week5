package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

//TDD
public class CalculatorTest {
    Calculator calc;

    @BeforeEach
    public void setup() {
        calc = new Calculator();
    }

    @Test
    public void testAdd_Success() {
        assertEquals(4, calc.add(2, 2));
    }

    @Test
    public void testSubtract_Success() {
        assertEquals(6, calc.subtract(9, 3));
    }

    @Test
    public void testMultiply_Success() {
        assertEquals(36, calc.multiply(6, 6));
    }

    @Test
    public void testDivide_Success() {
        assertEquals(10, calc.divide(100, 10));
    }

    @Test
    public void testAdd_Fail() {
        Exception ex = assertThrows(ArithmeticException.class,
                () -> calc.add(Integer.MAX_VALUE, 1));
        assertEquals("Integer underflow", ex.getMessage());
    }

    @Test
    public void testSubtract_Fail() {
        Exception ex = assertThrows(ArithmeticException.class,
                () -> calc.subtract(Integer.MIN_VALUE, 1));
        assertEquals("Integer underflow", ex.getMessage());
    }

    @Test
    public void testMultiply_Fail() {
        Exception ex = assertThrows(ArithmeticException.class,
                () -> calc.multiply(Integer.MAX_VALUE, 2));
        assertEquals("Integer underflow", ex.getMessage());
    }

    @Test
    public void testDivide_Fail() {
        Exception ex = assertThrows(ArithmeticException.class,
                () -> calc.divide(10, 0));
        assertEquals("Cannot divide by zero", ex.getMessage());
    }
}