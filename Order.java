package restaurantsystem;


public class Order {

    int ID;
    String customerName;
    String foodName;
    double price;

    public Order(int ID, String customerName,
                 String foodName, double price) {

        this.ID = ID;
        this.customerName = customerName;
        this.foodName = foodName;
        this.price = price;
    }

    @Override
    public String toString() {

        return "\nID           : " + ID +
                "\nCustomer     : " + customerName +
                "\nFood         : " + foodName +
                "\nPrice        : $" + price;
    }
}