package uz.pdp.forLesson.for4_6;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class forForth {
    static void main() throws ParseException {

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ddMMyyyy");

        String formattedDay = "12011232";
        Date parse = simpleDateFormat.parse(formattedDay);
        System.out.println(parse);
    }
}
