public class Main {

    public static void main(String[] args) {
        Order order = new Order();

        // Initial status
        System.out.println("Initial status: " + order.getStatus());

        // Valid transition: OPEN -> PAID
        order.pay();
        System.out.println("After payment: " + order.getStatus());

        // Valid transition: PAID -> SHIPPED
        order.ship();
        System.out.println("After shipping: " + order.getStatus());

        System.out.println();

        // Test invalid transitions
        Order invalidOrder = new Order();

        try {
            invalidOrder.ship(); // Not paid yet
        } catch (IllegalStateException e) {
            System.out.println("Error (ship before pay): " + e.getMessage());
        }

        try {
            invalidOrder.pay();
            invalidOrder.pay(); // Pay twice
        } catch (IllegalStateException e) {
            System.out.println("Error (pay twice): " + e.getMessage());
        }
    }
}