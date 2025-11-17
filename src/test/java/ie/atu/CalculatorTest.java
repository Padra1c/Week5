package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    Calculator calc;

    public void setup()
    {
        calc = new Calculator();
    }
    @BeforeEach
    public void setup()
    {
        calc = new Calculator();
    }
    @Test
    public void testAdd_Success();
    {
        assertEquals(4, calc.add(16, 4));
    }
}
