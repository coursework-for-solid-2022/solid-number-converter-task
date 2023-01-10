package test;

import Conversion.BinaryToDecimal;
import Conversion.DecimalToBinary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DecimalToBinaryTest {
    private DecimalToBinary decimalToBinary;
    private String negativeDecimalNumber;
    private String validDecimalNumber;
    private String outOfRangeInvalidNumber;

    @BeforeEach
    void setUp() {
        this.decimalToBinary = new DecimalToBinary();
        this.negativeDecimalNumber = "-9801010";
        this.validDecimalNumber = "89768";
        this.outOfRangeInvalidNumber = "367567576879898989";
    }

    @Test
    public void shouldPassWhenValidDecimalNumberPasssed() {
        assertEquals("10101111010101000", decimalToBinary.convert(validDecimalNumber));
    }

    @Test
    public void shouldFailWhenNegativeDecimalNumberPassed() {
        Exception exception = assertThrows(Exception.class, () -> decimalToBinary.convert(negativeDecimalNumber));
        assertTrue(exception.getMessage().contains("Given decimal number is not valid!"));
    }

    @Test
    public void shouldFailWhenOutOfRangeDecimalNumberPassed() {
        Exception exception = assertThrows(Exception.class, () -> decimalToBinary.convert(outOfRangeInvalidNumber));
        assertTrue(exception.getMessage().contains("Given decimal number is not valid!"));
    }
}
