import converters.Convertable;

import java.util.ArrayList;
import java.util.Map;

public class InputValidator {
    Map<ConversionType, Convertable> availableConversions;
    final String INVALID_CONVERSION_MESSAGE = "Conversion from %s to %s is not supported";

    public InputValidator(Map<ConversionType, Convertable> availableConversions) {
        this.availableConversions = availableConversions;
    }

    public boolean validateNumberOfArguments(String[] args){
        return args.length >= 3;
    }

    public ArrayList<String> validateConversionsAvailability(String typeToBeConverted, String typeAfterConversion){
        ArrayList<String> errors = new ArrayList<>();
        if (availableConversions.get(new ConversionType(typeToBeConverted, typeAfterConversion)) == null){
            errors.add(String.format(INVALID_CONVERSION_MESSAGE, typeToBeConverted, typeAfterConversion));
        }
        return errors;
    }
}
