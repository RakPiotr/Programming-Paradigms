public class Main {

    public static void main(String[] args) {
        // initial machine resources
        CoffeeMachine machine = new CoffeeMachine(500, 200, 300, 10);

        CoffeeMachineConsole console = new CoffeeMachineConsole(machine);
        console.start();
    }
}