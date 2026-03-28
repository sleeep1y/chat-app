package uz.pdp.forLesson.for4_7;

import java.io.*;

public class SerializationExampleE {
    static void main() {

        EmployeeForE original = new EmployeeForE("Yahyo Mirzayorov", "18", "943572725");
        System.out.println("Original: " + original);

        serialize(original);
        EmployeeForE deserialized = deserialize();
        System.out.println("Deserialized: " + deserialized);
    }

    private static void serialize(EmployeeForE employeeForE) {
        File file = new File("serdeser/file.txt");
        file.getParentFile().mkdir();

        try(FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos)){
            oos.writeObject(employeeForE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static EmployeeForE deserialize() {
        File file = new File("serdeser/file.txt");

        try (FileInputStream fim = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fim)) {
            return (EmployeeForE) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
