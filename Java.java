package loginova;

public class Java {
    public static void main(String[] args) {
        System.out.println("Тестирование MovablePoint:");

        // Создание и тестирование MovablePoint
        MovablePoint point = new MovablePoint(0, 0, 2, 3);
        System.out.println("Начальная позиция: " + point);

        point.moveUp();
        System.out.println("После moveUp(): " + point);

        point.moveRight();
        System.out.println("После moveRight(): " + point);

        point.moveDown();
        System.out.println("После moveDown(): " + point);

        point.moveLeft();
        System.out.println("После moveLeft(): " + point);

        System.out.println("\n=== Тестирование MovableCircle ===");
        // Создание и тестирование MovableCircle
        MovableCircle circle = new MovableCircle(10, 20, 1, 2, 5);
        System.out.println("Начальная позиция: " + circle);

        circle.moveUp();
        System.out.println("После moveUp(): " + circle);

        circle.moveRight();
        System.out.println("После moveRight(): " + circle);

        circle.moveDown();
        System.out.println("После moveDown(): " + circle);

        circle.moveLeft();
        System.out.println("После moveLeft(): " + circle);

        System.out.println("Результат:");
        // Демонстрация полиморфизма через интерфейс
        Movable[] movableObjects = new Movable[2];
        movableObjects[0] = new MovablePoint(5, 5, 1, 1);
        movableObjects[1] = new MovableCircle(15, 25, 2, 1, 8);

        for (Movable obj : movableObjects) {
            System.out.println("До смещения: " + obj);
            obj.moveUp();
            obj.moveRight();
            System.out.println("После moveUp() и moveRight(): " + obj);
            System.out.println("---");
        }

    }
}
