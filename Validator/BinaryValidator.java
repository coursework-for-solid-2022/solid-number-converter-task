package Validator;

public class BinaryValidator implements Validatable {
    public boolean validate(String number) {
        if ( doesNumberContainsValidDigits(number) && !isNumberOutOfRange(number)) {

            return true;
        }
        return false;
    }

    private boolean doesNumberContainsValidDigits(String number) {
        long occurrencesOfOtherDigitsThan01 = number.chars().filter(ch -> ch != '1' && ch != '0').count();
        if (occurrencesOfOtherDigitsThan01 > 0) {
            return false;
        }
        return true;
    }

    private boolean isNumberOutOfRange(String number) {
        char firstChar = number.charAt(0);
        int lengthfNumber = number.length();

        // then it exceeds int_max = 2147483647
        if (lengthfNumber > 31 && firstChar == '1' ) {
            return true;
        }
        return false;
    }
}
