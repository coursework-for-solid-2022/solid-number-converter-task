package converters;

import typeValidators.Validator;

import java.util.List;

public class DecimalToBinary implements Convertable {
    private final Validator decimalValidator;

    public DecimalToBinary(Validator decimalValidator) {
        this.decimalValidator = decimalValidator;
    }

    @Override
    public String convert(String numberToConvert) {
        return Integer.toBinaryString(Integer.parseInt(numberToConvert));
    }

    @Override
    public List<String> validate(String numberToConvert){
        return decimalValidator.validate(numberToConvert);
    }
}
