package uz.pdp.homework_lesson_5_1;

public abstract class Person {

    private String name;
    private double phone;

    public Person(String name, double phone) {
        this.name = name;
        this.phone = phone;
    }

    public abstract void speak();
    public abstract void walk();

}
