import converters.BinaryToDecimal;
import converters.Convertable;
import converters.DecimalToBinary;
import parsers.ArgsParser;
import printers.ErrorPrinter;
import typeValidators.BinaryValidator;
import typeValidators.DecimalValidator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConverterApp {
    ArgsParser argsParser;
    InputValidator inputValidator;
    StrategyPicker strategyPicker;
    Map<ConversionType, Convertable> availableConversions = new HashMap<>();

    {
        availableConversions.put(new ConversionType("decimal", "binary"), new DecimalToBinary(new DecimalValidator()));
        availableConversions.put(new ConversionType("binary", "decimal"), new BinaryToDecimal(new BinaryValidator()));
    }

    ConverterApp(){
        argsParser = new ArgsParser();
        inputValidator = new InputValidator(availableConversions);
        strategyPicker = new StrategyPicker(availableConversions);
    }

    public static void main(String[] args){
        ConverterApp converterApp = new ConverterApp();
        converterApp.convert(args);
    }

    public void convert(String[] args){

        if (!inputValidator.validateNumberOfArguments(args)){
            System.out.println("App requires 3 arguments <value> <type_to_be_converted> <type_after_conversion>");
            return;
        }

        String[] parsedArgs = argsParser.parse(args);

        String conversionFrom= parsedArgs[1];
        String conversionTo = parsedArgs[2];
        String value = parsedArgs[0];

        List<String> availability_errors = inputValidator.validateConversionsAvailability(conversionFrom, conversionTo);

        if(availability_errors.size()>0){
            ErrorPrinter.print(availability_errors);
            return;
        }

        Convertable convertable = strategyPicker.pickStrategy(new ConversionType(conversionFrom, conversionTo));
        List<String> value_errors = convertable.validate(value);

        if(value_errors.size()!=0){
            ErrorPrinter.print(value_errors);
            return;
        }
        String convertedValue = convertable.convert(value);
        System.out.println("Converted value is:  " + convertedValue);

    }
}
