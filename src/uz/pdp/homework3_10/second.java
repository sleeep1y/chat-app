package uz.pdp.homework3_10;

import java.util.Locale;
import java.util.ResourceBundle;

public class second {
    static void main() {
        IO.print("Chose some number which you want to be known(en -> 1/ uz -> 2/ fr -> 3): ");
        int command = Integer.parseInt(IO.readln());

        Locale locale = Locale.ENGLISH;

        switch (command) {
            case 1 -> locale = new Locale("en", "US");
            case 2 -> locale = new Locale("uz", "UZ");
            case 3 -> locale = new Locale("fr", "FR");
            default -> System.out.println("You have not chosen number");
        }

        ResourceBundle bandle = ResourceBundle.getBundle("massages", locale);
        System.out.println(bandle.getString("welcome_message"));
        System.out.println(bandle.getString("error_not_found"));
        System.out.println(bandle.getString("button_save"));
    }
}
