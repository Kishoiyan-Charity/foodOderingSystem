// import java.util.ArrayList;
// import java.util.List;

// class Order implements Discountable {
//     private String orderId;
//     private Customer customer;
//     private List<FoodItem> items;
//     private String status;
//     private double discountPercentage;
//     private boolean isPaid;

//     public Order(String orderId, Customer customer) {
//         this.orderId = orderId;
//         this.customer = customer;
//         this.items = new ArrayList<>();
//         this.status = "Pending";
//         this.discountPercentage = 0.0;
//         this.isPaid = false;
//     }

//     public String getOrderId() { return orderId; }
//     public String getStatus() { return status; }
//     public void setStatus(String status) { this.status = status; }
//     public boolean isPaid() { return isPaid; }

//     // Condition check for unavailable items (Task 6)
//     public void addItem(FoodItem item) {
//         if (item.isAvailable()) {
//             items.add(item);
//             System.out.println("Added to order: " + item.getName());
//         } else {
//             System.out.println("Sorry, '" + item.getName() + "' is currently unavailable and cannot be added.");
//         }
//     }

//     // Calculate total with discount (Task 4)
//     public double calculateTotal() {
//         double subtotal = 0.0;
//         for (FoodItem item : items) {
//             subtotal += item.getPrice();
//         }
//         return subtotal * (1 - discountPercentage);
//     }

//     // Apply promotional discount (Task 5)
//     @Override
//     public void applyDiscount(String promoCode) {
//         if ("SAVE10".equalsIgnoreCase(promoCode)) {
//             this.discountPercentage = 0.10;
//             System.out.println("Promo code 'SAVE10' applied: 10% discount.");
//         } else if ("WELCOME20".equalsIgnoreCase(promoCode)) {
//             this.discountPercentage = 0.20;
//             System.out.println("Promo code 'WELCOME20' applied: 20% discount.");
//         } else {
//             System.out.println("Invalid promo code.");
//         }
//     }

//     // Validate payment before confirming order (Task 6)
//     public void checkout(Payment payment) {
//         if (items.isEmpty()) {
//             System.out.println("Cannot checkout an empty order.");
//             return;
//         }
//         if (payment == null) {
//             System.out.println("Invalid payment method selected.");
//             return;
//         }
//         if (payment.processPayment()) {
//             this.isPaid = true;
//             this.status = "Confirmed";
//             System.out.println("Order " + orderId + " payment verified and confirmed!");
//         } else {
//             System.out.println("Order " + orderId + " remains unpaid. Please try another payment method.");
//         }
//     }

//     public void displayOrderSummary() {
//         System.out.println("\n=== ORDER SUMMARY (" + orderId + ") ===");
//         System.out.println("Customer: " + customer.getName());
//         System.out.println("Status: " + status + " | Paid: " + (isPaid ? "Yes" : "No"));
//         System.out.println("Items:");
//         for (FoodItem item : items) {
//             System.out.printf("  - %s: $%.2f%n", item.getName(), item.getPrice());
//         }
//         if (discountPercentage > 0) {
//             System.out.printf("Discount Applied: %.0f%%%n", discountPercentage * 100);
//         }
//         System.out.printf("Total Due: $%.2f%n", calculateTotal());
//         System.out.println("==============================\n");
//     }
// }