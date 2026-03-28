package uz.pdp.homework3_8;

class Car {
    String name;
    String color;
    String model;

    public Car(String name, String color, String model) {
        this.name = name;
        this.color = color;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Car{nomi='" + name + "', rangi='" + color + "', modeli='" + model + "'}";
    }
}
