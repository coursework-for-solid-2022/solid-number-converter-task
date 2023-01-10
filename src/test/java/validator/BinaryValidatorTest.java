package validator;

import org.example.validator.BinaryValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BinaryValidatorTest {
    private BinaryValidator binaryValidator;

    @BeforeEach
    void setUp() {
        binaryValidator = new BinaryValidator();
    }

    @Test
    public void shouldFailWhenNumberContainsDigitsOtherThan01() {
        assertEquals(false, binaryValidator.validate("1123"));
    }

    @Test
    public void shouldPassWhenValidBinaryNumberIsPassed() {
        assertEquals(true, binaryValidator.validate("1010"));
    }

    @Test
    public void shouldFailIfNumberIsOutOfRange() {
        assertEquals(false, binaryValidator.validate("10000000000000000000000000000000"));

    }

    @Test
    public void shouldPassIfNumberIsIntegerMaxLimit() {
        assertEquals(true, binaryValidator.validate("1111111111111111111111111111111"));
    }
}
