package uz.pdp.homework3_2;

public class AnimalHouse<A extends Animal> {
    private A typeOfAnimal;

    public A getTypeOfAnimal() {
        return typeOfAnimal;
    }

    public void setTypeOfAnimal(A typeOfAnimal) {
        this.typeOfAnimal = typeOfAnimal;
    }

    static void main() {
        AnimalHouse<Dog> dogAnimalHouse = new AnimalHouse<>();
        dogAnimalHouse.setTypeOfAnimal(new Dog());

        AnimalHouse<Cat> catAnimalHouse = new AnimalHouse<>();
        catAnimalHouse.setTypeOfAnimal(new Cat());
    }
}

class Animal {

}

class Cat extends Animal {}

class Dog extends Animal {}

class Horse extends Animal {}

class Sheep extends Animal {}
