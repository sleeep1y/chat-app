package uz.pdp.forLesson.for4_8;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class first {
    static void main() {

        String text = "My name is Yahyo, My phone number is +998943572725, My home address 77";

        Pattern pattern = Pattern.compile("\\d");
        Matcher matcher = pattern.matcher(text);

        int count = 0;
        while (matcher.find()) {
            count++;
        }
        System.out.println("Find count of numbers: " + count);
    }
}
