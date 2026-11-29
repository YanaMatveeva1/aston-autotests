package lesson4.animals;

public class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = food;
    }

    // Кот съедает еду, только если её хватает
    public boolean decreaseFood(int amount) {
        if (amount <= food) {
            food = food - amount;
            return true;
        }
        return false;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food = food + amount;
        }
    }

    public void printInfo() {
        System.out.println("В миске еды: " + food);
    }
}