import org.example.Converter;
import org.example.conversion.BinaryToDecimal;
import org.example.conversion.DecimalToBinary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConverterTest {
    private Converter converterDecimalToBinary;
    private Converter converterBinaryToDecimal;
    private DecimalToBinary decimalToBinary;
    private BinaryToDecimal binaryToDecimal;
    private String invalidDecimalNumber;
    private String validDecimalNumber;
    private String invalidBinaryNumber;
    private String validBinaryNumber;


    @BeforeEach
    void setUp() {
        this.decimalToBinary = new DecimalToBinary();
        this.binaryToDecimal = new BinaryToDecimal();
        this.converterDecimalToBinary = new Converter(decimalToBinary);
        this.converterBinaryToDecimal = new Converter(binaryToDecimal);
        this.invalidDecimalNumber = "-500.35";
        this.validDecimalNumber = "835";
        this.invalidBinaryNumber = "435650101";
        this.validBinaryNumber = "1110101";
    }

    @Test
    public void ConversionToBinaryShouldPassWhenPassedValidDecimalNumber() {
        assertEquals("1101000011", decimalToBinary.convert(validDecimalNumber));
    }

    @Test
    public void ConversionToBinaryShouldFailWhenPassedInvalidDecimalNumber() {
        Exception exception = assertThrows(Exception.class, () -> decimalToBinary.convert(invalidDecimalNumber));
        assertTrue(exception.getMessage().contains("Given decimal number is not valid! Make sure it's not negative and it is in range of Integer."));
    }

    @Test
    public void ConversionToDecimalShouldPassWhenPassedValidBinaryNumber() {
        assertEquals("117", binaryToDecimal.convert(validBinaryNumber));
    }

    @Test
    public void ConversionToDecimalShouldFailWhenPassedInvalidBinaryNumber() {
        Exception exception = assertThrows(Exception.class, () -> binaryToDecimal.convert(invalidBinaryNumber));
        assertTrue(exception.getMessage().contains("Given binary number is not valid! Make sure it contains only \'0\', \'1\' and is not out of range."));
    }
}
