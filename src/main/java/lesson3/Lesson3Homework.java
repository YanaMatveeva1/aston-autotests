package lesson3;

public class Lesson3Homework {
    public static void main(String[] args) {
        System.out.println("--- Задание 2 ---");

        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.09.2024",
                "Apple Inc.", "USA", 6299, false);
        productsArray[2] = new Product("Xiaomi 15", "20.11.2024",
                "Xiaomi", "China", 3999, true);
        productsArray[3] = new Product("Google Pixel 9", "10.08.2024",
                "Google LLC", "USA", 4799, false);
        productsArray[4] = new Product("Nothing Phone 3", "05.07.2025",
                "Nothing Technology", "England", 3499, false);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printInfo();
        }

        System.out.println("--- Задание 3 ---");

        Park park = new Park("Парк Горького");

        Park.Attraction wheel = park.new Attraction("Колесо обозрения", "10:00-22:00", 500);
        Park.Attraction coaster = park.new Attraction("Американские горки", "11:00-20:00", 800);

        wheel.printInfo();
        coaster.printInfo();
    }
}