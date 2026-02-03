public class Expense {
    String name;
    int amount;

    public Expense(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return name + "," + amount;
    }
}
