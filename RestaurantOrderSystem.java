package restaurantsystem;

public class RestaurantOrderSystem {

    public static void main(String[] args) {

        Queue<Order> orders = new Queue<>(10);

        // Add Orders
        orders.enqueue(new Order(101, "Naxwo", "Rice", 2));
        orders.enqueue(new Order(102, "Mohamed", "Chips", 3));
        orders.enqueue(new Order(103, "Abdikadir", "Chicken", 10));

        // Display All Orders
        System.out.println("All Orders");
        orders.Display();

        System.out.println();

        // Display First Order
        System.out.println("First Order");
        System.out.println(orders.first());

        System.out.println();

        // Display Last Order
        System.out.println("Last Order");
        System.out.println(orders.last());

        System.out.println();

        // Process First Order
        System.out.println("Processing Order");
        System.out.println(orders.dequeue());

        System.out.println();

        // Count Remaining Orders
        System.out.println("Remaining Orders: " + orders.size());

        System.out.println();

        // Check Queue
        System.out.println("Is Queue Empty? " + orders.isEmpty());

        System.out.println();

        // Display Remaining Orders
        System.out.println("Remaining Orders");
        orders.Display();

    }
}