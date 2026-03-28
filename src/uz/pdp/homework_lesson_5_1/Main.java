package uz.pdp.homework_lesson_5_1;

public class Main {
    static void main() {
        Person student = new Student("John", 992313221);
        Person teacher = new Teacher("Anna", 324322121);
        Person parent = new Parent("Malik", 324352312);

        student.speak();
        student.walk();

        teacher.speak();
        teacher.walk();

        parent.speak();
        parent.walk();
    }
}
