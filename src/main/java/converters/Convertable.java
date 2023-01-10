package converters;

import java.util.List;

public interface Convertable {
    String convert(String numberToConvert);
    List<String> validate(String numberToConvert);
}
