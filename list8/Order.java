public class Order {

    public enum Status {
        OPEN,
        PAID,
        SHIPPED
    }

    private Status status;

    // New orders start as OPEN
    public Order() {
        this.status = Status.OPEN;
    }

    // Get current status
    public Status getStatus() {
        return status;
    }

    // Change status from OPEN -> PAID
    public void pay() {
        if (status != Status.OPEN) {
            throw new IllegalStateException(
                    "Order can be paid only when it is OPEN"
            );
        }
        status = Status.PAID;
    }

    // Change status from PAID -> SHIPPED
    public void ship() {
        if (status != Status.PAID) {
            throw new IllegalStateException(
                    "Order can be shipped only when it is PAID"
            );
        }
        status = Status.SHIPPED;
    }
}