package converters;

import typeValidators.Validator;
import java.util.List;


public class BinaryToDecimal implements Convertable {
    private final Validator binaryValidator;

    public BinaryToDecimal(Validator binaryValidator) {
        this.binaryValidator = binaryValidator;
    }


    @Override
    public String convert(String numberToConvert) {
        int decimal = Integer.parseInt(numberToConvert,2);
        return Integer.toString(decimal);
    }

    @Override
    public List<String> validate(String numberToConvert){
        return binaryValidator.validate(numberToConvert);
    }
}
