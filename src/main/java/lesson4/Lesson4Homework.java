package lesson4;

import lesson4.animals.*;
import lesson4.shapes.*;

public class Lesson4Homework {
    public static void main(String[] args) {
        System.out.println("--- Задание 1 ---");

        Dog bobik = new Dog("Бобик");
        Cat barsik = new Cat("Барсик", 10);

        bobik.run(150);
        bobik.run(600);
        bobik.swim(5);
        bobik.swim(20);

        barsik.run(150);
        barsik.run(250);
        barsik.swim(5);

        System.out.println();

        Cat[] cats = new Cat[3];
        cats[0] = new Cat("Мурзик", 15);
        cats[1] = new Cat("Пушок", 20);
        cats[2] = new Cat("Рыжик", 10);

        Bowl bowl = new Bowl(30);
        bowl.printInfo();

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl);
        }

        for (int i = 0; i < cats.length; i++) {
            cats[i].printInfo();
        }
        bowl.printInfo();

        bowl.addFood(50);
        bowl.printInfo();

        System.out.println();
        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println("--- Задание 2 ---");

        Shape circle = new Circle(5, "красный", "чёрный");
        Shape rectangle = new Rectangle(4, 6, "синий", "белый");
        Shape triangle = new Triangle(3, 4, 5, "зелёный", "жёлтый");

        System.out.println("Круг:");
        circle.printInfo();
        System.out.println("Прямоугольник:");
        rectangle.printInfo();
        System.out.println("Треугольник:");
        triangle.printInfo();
    }
}