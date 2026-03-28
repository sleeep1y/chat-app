package uz.pdp.homework3_6;

public class forTest {
    private String Name;
    private String Phone;

    public forTest(String name, String phone) {
        Name = name;
        Phone = phone;
    }

    public String getName() {
        return Name;
    }

    @Override
    public String toString() {
        return "forTest{" +
                "Name='" + Name + '\'' +
                ", Phone='" + Phone + '\'' +
                '}';
    }
}
