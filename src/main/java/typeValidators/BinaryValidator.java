package typeValidators;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BinaryValidator implements Validator{
    @Override
    public List<String> validate(String type) {
        List<String> errors = new ArrayList<>();
        Pattern pattern = Pattern.compile("[01]+");
        Matcher matcher = pattern.matcher(type);
        boolean isValid = matcher.matches();
        if(!isValid){
            errors.add("Number passed as binary is invalid");
        }
        return errors;
    }
}
