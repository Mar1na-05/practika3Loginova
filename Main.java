package loginova;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];

        shapes[0] = new Circle(5.0, "blue", true);
        shapes[1] = new Rectangle(4.0, 6.0, "green", false);
        shapes[2] = new Square(3.0, "red", true);

        System.out.println("Результат:");
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
            System.out.println("Area: " + shape.getArea());
            System.out.println("Perimeter: " + shape.getPerimeter());
            System.out.println("Color: " + shape.getColor());
            System.out.println("Filled: " + shape.isFilled());
            System.out.println("---");
        }

        // Демонстрация специфических методов подклассов
        System.out.println("=== Специфические методы подклассов ===");

        Circle circle = new Circle(3.0);
        System.out.println("Circle radius: " + circle.getRadius());

        Rectangle rectangle = new Rectangle(2.0, 4.0);
        System.out.println("Rectangle width: " + rectangle.getWidth());
        System.out.println("Rectangle length: " + rectangle.getLength());

        Square square = new Square(5.0);
        System.out.println("Square side: " + square.getSide());
        // Демонстрация переопределения методов в Square
        square.setWidth(10.0);
        System.out.println("After setWidth(10.0):");
        System.out.println("Square width: " + square.getWidth());
        System.out.println("Square length: " + square.getLength());
        System.out.println("Square area: " + square.getArea());

    }
}

