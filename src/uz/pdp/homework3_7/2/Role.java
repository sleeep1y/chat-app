package uz.pdp.homework3_7;

public enum Role {
    GRANDPA, GRANDMA, FATHER, MOTHER, CHILD
}

// User classi
class User {
    private String name;
    private String phone;
    private Role role;

    public User(String name, String phone, Role role) {
        this.name = name;
        this.phone = phone;
        this.role = role;
    }

    @Override
    public String toString() {
        return String.format("%s (%s, tel: %s)", name, role, phone);
    }
}
