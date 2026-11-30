// import java.util.List;

// // Abstract Parent Class
// abstract class User {
//     private String userId;
//     private String name;
//     private String email;

//     public User(String userId, String name, String email) {
//         this.userId = userId;
//         this.name = name;
//         this.email = email;
//     }

//     public String getUserId() { return userId; }
//     public String getName() { return name; }
//     public String getEmail() { return email; }

//     public abstract void displayRole();
// }

// // Customer Subclass
// class Customer extends User {
//     private String deliveryAddress;

//     public Customer(String userId, String name, String email, String deliveryAddress) {
//         super(userId, name, email);
//         this.deliveryAddress = deliveryAddress;
//     }

//     @Override
//     public void displayRole() {
//         System.out.println("Role: Customer | Delivery Address: " + deliveryAddress);
//     }

//     // Loop through menu items (Task 6)
//     public void browseMenu(List<FoodItem> menu) {
//         System.out.println("\n--- RESTAURANT MENU ---");
//         for (FoodItem item : menu) {
//             System.out.println(item);
//         }
//     }
// }

// // RestaurantStaff Subclass
// class RestaurantStaff extends User {
//     private String position;

//     public RestaurantStaff(String userId, String name, String email, String position) {
//         super(userId, name, email);
//         this.position = position;
//     }

//     @Override
//     public void displayRole() {
//         System.out.println("Role: Restaurant Staff (" + position + ")");
//     }

//     // Update order status (Task 4)
//     public void updateOrderStatus(Order order, String newStatus) {
//         order.setStatus(newStatus);
//         System.out.println("Staff [" + getName() + "] updated Order " + order.getOrderId() + " to: " + newStatus);
//     }
// }