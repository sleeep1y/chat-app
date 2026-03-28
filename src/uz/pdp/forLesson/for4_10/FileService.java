package uz.pdp.forLesson.for4_10;

import java.io.*;
import java.time.LocalDateTime;

public class FileService {
    static void save(Authorization authorization) {
        File file = new File("FilesForRead", "FileService");

        try (FileWriter fileWriter = new FileWriter(file)) {
            fileWriter.append(authorization.getEmail());
            fileWriter.append("\n");
            fileWriter.append(authorization.getPassword());
            fileWriter.append("\n");
            fileWriter.append(authorization.getLocalDateTime().toString());
            fileWriter.append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static Authorization read() {
        File file = new File("FilesForRead", "FileService");

        try (FileReader fr = new FileReader(file)) {
            BufferedReader br = new BufferedReader(fr);

            String email = br.readLine();
            String password = br.readLine();
            String dateTime = br.readLine();
            LocalDateTime localDateTime = LocalDateTime.parse(dateTime);

            Authorization auth = new Authorization(email, password);
            auth.setLocalDateTime(localDateTime);
            return auth;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    static void saveMassage(String email, String massage, LocalDateTime localDateTime) {
        File file = new File("FilesForRead", "FileService");
        try (FileWriter fileWriter = new FileWriter(file, true)) {
            fileWriter
                    .append(email).append(" | ")
                    .append(massage).append(" | ")
                    .append(localDateTime.toString()).append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
