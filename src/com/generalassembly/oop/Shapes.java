package com.generalassembly.oop;

public class Shapes {
    public double getCircumference() {
        return 0;
    }

    public double getArea() {
        return 0;
    }

    private static String getCircumferenceAndArea(Shapes shape){
        return shape.getCircumference() + ", " + shape.getArea();
    }

    public static void main(String[] args) {
        Triangle triangle = new Triangle(3.0, 4.0, 5.0);
        Rectangle rectangle = new Rectangle(4.0, 5.0);
        Square square = new Square(4.0, 4.0);
        Circle circle = new Circle(4.0);
        System.out.println("Triangle circumference,area= " + getCircumferenceAndArea(triangle));
        System.out.println("Rectangle circumference,area= " + getCircumferenceAndArea(rectangle));
        System.out.println("Square circumference,area= " + getCircumferenceAndArea(square));
        System.out.println("Circle circumference,area= " + getCircumferenceAndArea(circle));
    }
}
