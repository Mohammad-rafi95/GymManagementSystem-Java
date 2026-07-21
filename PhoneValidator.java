public class PhoneValidator {

    public static boolean isValid(String phoneNumber) {

        return phoneNumber.length() == 10
                && phoneNumber.matches("\\d{10}");
    }
}