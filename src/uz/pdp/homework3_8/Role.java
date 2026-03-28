package uz.pdp.homework3_8;

enum Role {
    FATHER, MOTHER, CHILD
}

class User implements Cloneable {
    String name;
    String phone;
    Role role;

    public User(String name, String phone, Role role) {
        this.name = name;
        this.phone = phone;
        this.role = role;
    }

    // Shallow copy uchun metod
    public User shallowCopy() {
        return this; // Obyektning o'ziga havola qaytaradi
    }

    // Deep copy uchun metod
    public User deepCopy() {
        return new User(this.name, this.phone, this.role); // Yangi xotira maydoni yaratadi
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', phone='" + phone + "', role=" + role + "}";
    }
}