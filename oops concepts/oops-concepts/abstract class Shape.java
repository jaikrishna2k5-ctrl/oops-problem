import java.util.Scanner;

abstract class Shape {

    String shapeName;

    void displayShape() {
        System.out.println("Shape: " + shapeName);
    }

    abstract double calculateArea();
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.shapeName = "Circle";
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.shapeName = "Rectangle";
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double calculateArea() {
        return length * breadth;
    }
}

public class ShapeApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Shape:");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        Shape shape; 

        if (choice == 1) {

            System.out.print("Enter radius: ");
            double radius = sc.nextDouble();

            shape = new Circle(radius);

        } else if (choice == 2) {

            System.out.print("Enter length: ");
            double length = sc.nextDouble();

            System.out.print("Enter breadth: ");
            double breadth = sc.nextDouble();

            shape = new Rectangle(length, breadth);

        } else {
            System.out.println("Invalid shape option");
            sc.close();
            return;
        }

        shape.displayShape();
        System.out.println("Area: " + shape.calculateArea());
    }
}