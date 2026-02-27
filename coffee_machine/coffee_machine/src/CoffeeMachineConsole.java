import java.util.Scanner;

public class CoffeeMachineConsole {

    private final CoffeeMachine machine;

    public CoffeeMachineConsole(CoffeeMachine machine) {
        this.machine = machine;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Coffee Machine!");
        System.out.println("Commands: espresso, latte, status, refill, exit");

        while (true) {
            System.out.print("> ");
            String cmd = scanner.nextLine().trim().toLowerCase();

            switch (cmd) {
                case "espresso":
                    machine.makeEspresso();
                    break;

                case "latte":
                    machine.makeLatte();
                    break;

                case "status":
                    machine.status();
                    break;

                case "refill":
                    System.out.print("Add water (ml): ");
                    int w = Integer.parseInt(scanner.nextLine());
                    System.out.print("Add beans (g): ");
                    int b = Integer.parseInt(scanner.nextLine());
                    System.out.print("Add milk (ml): ");
                    int m = Integer.parseInt(scanner.nextLine());
                    System.out.print("Add cups: ");
                    int c = Integer.parseInt(scanner.nextLine());
                    machine.refill(w, b, m, c);
                    break;

                case "exit":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Unknown command. Try again.");
            }
        }
    }
}