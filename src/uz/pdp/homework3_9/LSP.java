package uz.pdp.homework3_9;

public class LSP {

    interface Shape {
        int getArea();
    }

    static class Rectangle implements Shape {
        int width, height;
        public int getArea() { return width * height; }
    }

    static class Square implements Shape {
        int side;
        public int getArea() { return side * side; }
    }

    public static void main(String[] args) {
        Shape rect = new Rectangle();
        Shape sq = new Square();

        printArea(rect);
        printArea(sq);
    }

    static void printArea(Shape shape) {
        System.out.println("Maydon: " + shape.getArea());
    }
}