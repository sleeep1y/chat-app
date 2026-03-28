package uz.pdp.forLesson.for4_6;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class forThird {
    static void main() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        while (true) {
            LocalDateTime date = LocalDateTime.now();
            System.out.println(date);
            System.out.println("Time is now: " + date.format(formatter));

            try {
                Thread.sleep(60_000);
            }catch (InterruptedException e) {
                System.out.println("Timer is finished!");
                break;
            }
        }
    }
}
