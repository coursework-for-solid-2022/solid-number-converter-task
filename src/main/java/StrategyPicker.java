import converters.Convertable;

import java.util.Map;


public class StrategyPicker {
    Map<ConversionType, Convertable> availableConversions;


    public StrategyPicker(Map<ConversionType, Convertable> availableConversions){
        this.availableConversions = availableConversions;
    }

    public Convertable pickStrategy(ConversionType conversionType){
        return availableConversions.get(conversionType);
    }

}
