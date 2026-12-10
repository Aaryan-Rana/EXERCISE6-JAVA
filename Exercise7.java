//CREATE AN enum FOR ORDER STATUS AND PRINT ALL VALUES.


public class Exercise7{
    enum OrderStatus {
        PENDING,
        PROCESSING,
        SHIPPED,
        DELIVERED,
        CANCELLED
    }
    public static void main(String[] args) {
        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status);
        }
    }
}
