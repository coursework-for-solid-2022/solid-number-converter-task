package org.example;

import org.example.conversion.BinaryToDecimal;
import org.example.conversion.Convertable;
import org.example.conversion.DecimalToBinary;

public class Main {
    public static void main(String[] args) {
        if (args.length != 3) {
            throw new IllegalArgumentException("Invalid number of arguments. Follow patter <value> <type_to_be_converted> <type_after_convertion>.");
        }

        String typeToBeConverted = args[1];
        String typeAfterConversion = args[2];
        String valueToConvert = args[0];

        StrategyMapper mapper = new StrategyMapper();

        mapper.addStrategyMapper("decimal", "binary", new DecimalToBinary());
        mapper.addStrategyMapper("binary", "decimal", new BinaryToDecimal());

        Convertable convertionType = mapper.getStrategy(typeToBeConverted, typeAfterConversion);

        Converter converter = new Converter(convertionType);
        System.out.println(converter.convert(valueToConvert));
    }
}