package uz.pdp.homework_lesson_5_1;

public class Teacher extends Person {


    public Teacher(String name, double phone) {
        super(name, phone);
    }

    @Override
    public void speak() {
        System.out.println("Teacher is speaking");
    }

    @Override
    public void walk() {
        System.out.println("Teacher is walking");
    }
}
