package uz.pdp.forLesson.for4_7;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Date;
import java.util.List;

public class FilesExample {
    static void main() throws IOException {

        Path path = Path.of("io/readme.txt");
        String readString = Files.readString(path);
        System.out.println(readString);
        List<String> readAllLines = Files.readAllLines(path);
        readAllLines.forEach(System.out::println);

        Path writePath = Path.of("nio/readme.txt");
        Files.createDirectories(writePath.getParent());

        Files.writeString(writePath, "Hello World" + new Date() + "\n",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND);

        if (! Files.exists(Path.of("nio", "readme2.txt"))) {
            Files.createFile(Path.of("nio", "readme2.txt"));
        }

        Path dirs = Path.of("nio", "f1", "f2", "f3");
        if (!Files.exists(dirs)) {
            Files.createDirectories(dirs);
        }
        Path file = dirs.resolve("readme3.txt");

        Path source = Path.of("io/readme.txt");
        Path target = dirs.resolve("copied_resolve.txt");
        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);



        Files.createDirectories(target.getParent());

        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
    }
}
