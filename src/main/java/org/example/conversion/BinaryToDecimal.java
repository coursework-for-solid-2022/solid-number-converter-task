package org.example.conversion;

import org.example.validator.BinaryValidator;

public class BinaryToDecimal implements Convertable {
    BinaryValidator validator;

    public BinaryToDecimal() {
        this.validator = new BinaryValidator();
    }

    public String convert(String number) {
        if (validator.validate(number)) {
            int radix = 2;
            return String.valueOf(Integer.parseInt(number, radix));
        } else {
            throw new NumberFormatException("Given binary number is not valid! Make sure it contains only \'0\', \'1\' and is not out of range.");
        }
    }
}
