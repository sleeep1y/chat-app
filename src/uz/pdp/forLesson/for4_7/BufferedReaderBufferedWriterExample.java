package uz.pdp.forLesson.for4_7;

import java.io.*;

public class BufferedReaderBufferedWriterExample {
    static void main() {
        File file = new File("io/readme.txt");

        try(FileWriter fw = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("Yahyo");
            bw.newLine();
            bw.write("18 years old");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileReader fr = new FileReader(file);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
