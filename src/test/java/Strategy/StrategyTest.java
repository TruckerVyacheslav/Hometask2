package Strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StrategyTest {
    private final float a = 12;
    private final float b = 2;

    @Test
    public void AdditionTest () {
        Calculator calculator = new Calculator(new Addition());
        assertEquals(14, calculator.calculate(12, 2));
    }
    @Test
    public void SubstractionTest () {
        Calculator calculator = new Calculator(new Substraction());
        assertEquals(10, calculator.calculate(12, 2));
    }
    @Test
    public void MultiplicationTest () {
        Calculator calculator = new Calculator(new Multiplication());
        assertEquals(24, calculator.calculate(12, 2));
    }
    @Test
    public void DivisionTest () {
        Calculator calculator = new Calculator(new Division());
        assertEquals(6, calculator.calculate(12, 2));
    }
}
