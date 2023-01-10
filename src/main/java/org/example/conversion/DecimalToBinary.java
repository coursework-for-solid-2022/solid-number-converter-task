package org.example.conversion;

import org.example.validator.DecimalValidator;

public class DecimalToBinary implements Convertable{
    DecimalValidator validator;

    public DecimalToBinary() {
        this.validator = new DecimalValidator();
    }

    public String convert(String number) {
        boolean validationResult = this.validator.validate(number);
        if (validationResult) {
            return Integer.toBinaryString(Integer.parseInt(number));
        } else {
            throw new NumberFormatException("Given decimal number is not valid! Make sure it's not negative and it is in range of Integer.");
        }
    }
}
