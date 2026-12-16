
abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Shapeareacalculator {
    public static void main(String[] args) {

        Shape shapes[] = {
            new Circle(5),
            new Rectangle(10, 5),
            new Triangle(8, 6)
        };

        double max = 0;
        String largest = "";

        for (Shape s : shapes) {
            double a = s.area();

            System.out.println(s.name + " Area: " + a);

            if (a > max) {
                max = a;
                largest = s.name;
            }
        }

        System.out.println("Largest Shape: " + largest);
        System.out.println("Largest Area: " + max);
    }
}