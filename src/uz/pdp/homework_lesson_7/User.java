package uz.pdp.homework_lesson_7;

public class User {

    private String name;
    private int phone;
    private Location location;

    {
        name = "No name";
        phone = 000000000;
        location = new Location(null, null, 0);
    }

    public User() {
    }

    public User(String name, int phone, Location location) {
        this.name = name;
        this.phone = phone;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public int getPhone() {
        return phone;
    }

    public Location getLocation() {
        return location;
    }
}