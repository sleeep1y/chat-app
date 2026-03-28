package uz.pdp.forLesson.for4_6;


import java.time.*;

public class TimeDates {
    static void main() {

        LocalDate now = LocalDate.now();
        System.out.println(now);

        LocalTime time = LocalTime.now();
        System.out.println(time);

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

        ZonedDateTime zonedDateTime = ZonedDateTime.now();
        System.out.println(zonedDateTime);

        Instant instant = Instant.now();
        System.out.println(instant);
    }
}
