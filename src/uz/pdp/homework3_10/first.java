package uz.pdp.homework3_10;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class first {
    static void main() {
        try {
            var properties = new Properties();
            String filePath = "src/uz/pdp/homework3_10/word.properties";
            FileReader fileReader = new FileReader(filePath);
            properties.load(fileReader);
            System.out.println("Barcha so'zlar: " + properties);

            String word = properties.getProperty("apple");
            System.out.println("Apple so'zining tarjimasi: " + word);

            System.out.println(" -Lug'at Ro'yxati- ");
            properties.forEach((key, value) -> System.out.println(key + "=>" + value));
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
