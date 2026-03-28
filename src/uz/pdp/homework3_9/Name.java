package uz.pdp.homework3_9;

import java.util.*;

public class Name {
    static void main() {
        var names = new String[20];
        names[0] = "Yahyo1";
        names[1] = "Yahyo2";
        names[2] = "Yahyo3";
        names[3] = "Yahyo4";
        names[4] = "Yahyo5";
        names[5] = "Yahyo6";
        names[6] = "Yahyo7";
        names[7] = "Yahyo8";
        names[8] = "Yahyo9";
        names[9] = "Yahyo10";
        names[10] = "Yahyo11";
        names[11] = "Yahyo12";
        names[12] = "Yahyo13";
        names[13] = "Yahyo14";
        names[14] = "Yahyo15";
        names[15] = "Yahyo16";
        names[16] = "Yahyo17";
        names[17] = "Yahyo18";
        names[18] = "Yahyo19";
        names[19] = "Yahyo20";

        List<String> nameList = new ArrayList<>(Arrays.asList(names));

        Collections.shuffle(nameList);
        System.out.println(nameList);
        nameList.sort(null);
        Optional<List<String>> listOptional = Optional.ofNullable(nameList);
        listOptional.ifPresent(list -> {
            for (String s : list) {
                System.out.println(s);
            }
        });
    }
}
