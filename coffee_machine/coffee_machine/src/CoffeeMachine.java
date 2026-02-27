public class CoffeeMachine {

    private int water;     // in ml
    private int beans;     // in grams
    private int milk;      // in ml
    private int cups;

    public CoffeeMachine(int water, int beans, int milk, int cups) {
        this.water = water;
        this.beans = beans;
        this.milk = milk;
        this.cups = cups;
    }

    public void status() {
        System.out.println("=== Coffee Machine Status ===");
        System.out.println("Water: " + water + " ml");
        System.out.println("Beans: " + beans + " g");
        System.out.println("Milk:  " + milk + " ml");
        System.out.println("Cups:  " + cups);
        System.out.println("=============================");
    }

    public boolean makeEspresso() {
        return makeCoffee(50, 18, 0);
    }

    public boolean makeLatte() {
        return makeCoffee(30, 18, 100);
    }

    private boolean makeCoffee(int waterNeeded, int beansNeeded, int milkNeeded) {
        if (water < waterNeeded) {
            System.out.println("Not enough water!");
            return false;
        }
        if (beans < beansNeeded) {
            System.out.println("Not enough beans!");
            return false;
        }
        if (milk < milkNeeded) {
            System.out.println("Not enough milk!");
            return false;
        }
        if (cups < 1) {
            System.out.println("Not enough cups!");
            return false;
        }

        water -= waterNeeded;
        beans -= beansNeeded;
        milk -= milkNeeded;
        cups--;

        System.out.println("Coffee made!");
        return true;
    }

    public void refill(int water, int beans, int milk, int cups) {
        this.water += water;
        this.beans += beans;
        this.milk += milk;
        this.cups += cups;
        System.out.println("Machine refilled.");
    }
}