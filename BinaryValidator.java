public class BinaryValidator implements Validatable{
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
        long occurrencesOf1Digit = number.chars().filter(ch -> ch == '1').count();

        // if binary number consists of more than 31 '1' it exceeds int_max = 2147483647
        if (occurrencesOf1Digit > 31 ) {
            return true;
        }
        return false;
    }
}
