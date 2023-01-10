package conversion;

import org.example.conversion.BinaryToDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BinaryToDecimalTest {
    private BinaryToDecimal binaryToDecimal;
    private String invalidBinaryNumber;
    private String validBinaryNumber;
    private String outOfRangeInvalidNumber;

    @BeforeEach
    void setUp() {
        this.binaryToDecimal = new BinaryToDecimal();
        this.invalidBinaryNumber = "9801010";
        this.validBinaryNumber = "100011111";
        this.outOfRangeInvalidNumber = "1111111111111111111111111111111111111111111";
    }

    @Test
    public void shouldPassWhenValidBinaryNumberPassed() {
        assertEquals("287", binaryToDecimal.convert(validBinaryNumber));
    }

    @Test
    public void shouldFailWhenInvalidBinaryNumberPassed() {
        Exception exception = assertThrows(Exception.class, () -> binaryToDecimal.convert(invalidBinaryNumber));
        assertTrue(exception.getMessage().contains("Given binary number is not valid! Make sure it contains only \'0\', \'1\' and is not out of range."));
    }

    @Test
    public void shouldFailWhenInvalidOutOfRangeBinaryNumberPassed() {
        Exception exception = assertThrows(Exception.class, () -> binaryToDecimal.convert(outOfRangeInvalidNumber));
        assertTrue(exception.getMessage().contains("Given binary number is not valid! Make sure it contains only \'0\', \'1\' and is not out of range."));
    }
}
