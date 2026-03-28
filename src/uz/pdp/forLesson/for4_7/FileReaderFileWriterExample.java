package uz.pdp.forLesson.for4_7;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReaderFileWriterExample {
    static void main() {

        write();

        File file = new File("io/readme.txt");
        try (FileReader fileReader = new FileReader(file)){
            StringBuilder sb = new StringBuilder();
            int ch = 0;
            while ((ch = fileReader.read()) != -1) {
                sb.append((char) ch);
            }
            System.out.println(sb);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void write() {
        File file = new File("io/readme.txt");
        try (FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.append("\n");
            fileWriter.append("Yahyo");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
