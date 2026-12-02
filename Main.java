import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Create FoodItem objects (Question 19)
        List<FoodItem> menu = new ArrayList<>();
        FoodItem burger = new FoodItem("F101", "Classic Cheeseburger", 12.50, true);
        FoodItem pizza = new FoodItem("F102", "Margherita Pizza", 15.00, true);
        FoodItem pasta = new FoodItem("F103", "Truffle Pasta", 18.00, false); // Unavailable
        FoodItem soda = new FoodItem("F104", "Iced Lemon Tea", 3.50, true);

        menu.add(burger);
        menu.add(pizza);
        menu.add(pasta);
        menu.add(soda);

        // 2. Instantiate Customer and RestaurantStaff (Question 20)
        Customer customer = new Customer("U001", "Alice Njeri", "alice@example.com", "45 Westlands Ave");
        RestaurantStaff chef = new RestaurantStaff("S001", "David Kamau", "david@restaurant.com", "Head Chef");

        customer.displayRole();
        
        chef.displayRole();

        // 3. Browse menu and place an order (Question 21)
        customer.browseMenu(menu);

        Order order1 = new Order("ORD-5001", customer);
        order1.addItem(burger);
        order1.addItem(pasta); // Triggers unavailable item check
        order1.addItem(soda);

        // Apply promotional discount
        order1.applyDiscount("SAVE10");

        // 4. Display order details BEFORE payment (Question 22)
        order1.displayOrderSummary();

        // 5. Process payment using Polymorphism (MobilePayment)
        double finalAmount = order1.calculateTotal();
        Payment payment = new MobilePayment("PAY-901", finalAmount, "+254700123456", "M-Pesa");
        order1.checkout(payment);

        // 6. Staff updates order status
        chef.updateOrderStatus(order1, "Preparing");
        chef.updateOrderStatus(order1, "Out for Delivery");

        // 7. Display order details AFTER payment and status updates (Question 22)
        order1.displayOrderSummary();
    }
}