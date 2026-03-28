package uz.pdp.homework_lesson_5_1;

public class Parent extends Person {


    public Parent(String name, double phone) {
        super(name, phone);
    }

    @Override
    public void speak() {
        System.out.println("Parent is speaking");
    }

    @Override
    public void walk() {
        System.out.println("Parent is walking");
    }
}
