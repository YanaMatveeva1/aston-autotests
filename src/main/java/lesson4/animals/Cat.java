package lesson4.animals;

public class Cat extends Animal {
    private int appetite;
    private boolean isFull;

    private static int catCount = 0;

    public Cat(String name, int appetite) {
        super(name, 200, 0);
        this.appetite = appetite;
        this.isFull = false;
        catCount++;
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать");
    }

    public void eat(Bowl bowl) {
        if (bowl.decreaseFood(appetite)) {
            isFull = true;
        }
    }

    public void printInfo() {
        if (isFull) {
            System.out.println(name + " сыт");
        } else {
            System.out.println(name + " голоден");
        }
    }

    public static int getCatCount() {
        return catCount;
    }
}