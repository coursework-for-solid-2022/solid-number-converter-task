package org.example.validator;

public class DecimalValidator implements Validatable {
    public boolean validate(String number) {
        if (!isNumberAValidInt(number)) {
            return false;
        }
        if (!isNumberPositive(number)) {
            return false;
        }
        return true;
    }

    private boolean isNumberPositive(String number) {
        if (Integer.parseInt(number) > 0) {
            return true;
        }
        return false;
    }

    private boolean isNumberAValidInt(String number) {
        try {
            Integer.parseInt(number);
        }catch (Exception e) {
            return false;
        }
        return true;
    }
}
