package uz.pdp.forLesson.for4_6;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class forSecond {

    public static LocalDate parseDate(String dateStr) {
        DateTimeFormatter[] formatters = {
                DateTimeFormatter.ofPattern("dd-MM-yyyy"),
                DateTimeFormatter.ofPattern("dd-MM-yyyy"),
                DateTimeFormatter.ofPattern("dd-MM-yyyy"),
                DateTimeFormatter.ofPattern("dd-MM-yyyy"),
                DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.ENGLISH)
        };
        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDate.parse(dateStr.trim(), formatter);
            }catch (DateTimeException e) {
            }
        }
        throw new IllegalArgumentException(
                "False Date format: " + dateStr +
                        "\nthe Formats which is supported: dd-MM-yyyy, dd/MM/yyyy, yyyy-MM-dd, dd.MM.yyyy, d MMMM yyyy"
        );
    }

    static void main() {
        System.out.println("Enter date (or 'exit' to quit):");

        while (true) {
            System.out.print("Date: ");
            String input = IO.readln();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("System is done.");
                break;
            }
            try {
                LocalDate date = parseDate(input);
                System.out.println("Parse is done successfully");
                System.out.println("   LocalDate : " + date);
                System.out.println("   Day       : " + date.getDayOfMonth());
                System.out.println("   Month     : " + date.getMonth());
                System.out.println("   Year      : " + date.getYear());
                System.out.println("   Every Day : " + date.getDayOfWeek());
                System.out.println();
            } catch (IllegalArgumentException e) {
                System.out.println("False: " + e.getMessage());
                System.out.println();
            }
        }
    }
}
