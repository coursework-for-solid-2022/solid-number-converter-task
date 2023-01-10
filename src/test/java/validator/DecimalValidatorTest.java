package validator;

import org.example.validator.DecimalValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DecimalValidatorTest {
    private DecimalValidator decimalValidator;

    @BeforeEach
    void setUp() {
        decimalValidator = new DecimalValidator();
    }

    @Test
    public void shouldFailWhenNumberIsNegative() {
        assertEquals(false, decimalValidator.validate("-5"));
    }

    @Test
    public void shouldPassWhenNumberIsValid() {
        assertEquals(true, decimalValidator.validate("100"));
    }

    @Test
    public void shouldFailWhenNumberIsOutOfIntRange() {
        assertEquals(false, decimalValidator.validate("2147483648"));
    }

    @Test
    public void shouldPassWhenNumberIsInIntRange() {
        assertEquals(true, decimalValidator.validate("2147483647"));
    }
}
