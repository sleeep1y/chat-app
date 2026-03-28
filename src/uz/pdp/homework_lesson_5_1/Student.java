package uz.pdp.homework_lesson_5_1;

public class Student extends Person {


    public Student(String name, double phone) {
        super(name, phone);
    }

    @Override
    public void speak() {
        System.out.println("Student is speaking");
    }

    @Override
    public void walk() {
        System.out.println("Student is walking");
    }
}
