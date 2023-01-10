package typeValidators;

import java.util.ArrayList;
import java.util.List;

public class DecimalValidator implements Validator{

    @Override
    public List<String> validate(String type) {
        List<String> errors = new ArrayList<>();
        try {
            Integer.parseInt(type);
        }
        catch(NumberFormatException e){
            errors.add("Number passed as decimal is invalid");
        }
        return errors;
    }
}
