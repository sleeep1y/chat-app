package uz.pdp.forLesson.for4_10;

import java.util.regex.Pattern;

public class Validator {

    public static boolean isValidEmail(String input) {
        if (input == null)
            throw new RuntimeException("Input cannot be null!!!");

        Pattern pattern = Pattern.compile("(\\w+)@(gmail)\\.(com)");
        return pattern.matcher(input).matches();

    }

    public static boolean isValidPassword(String input) {
        if (input == null)
            throw new RuntimeException("Input cannot be null!!!");

        Pattern pattern = Pattern.compile("\\w{8,}");
        return pattern.matcher(input).matches();
    }
}
