// // Abstract Payment Class
// abstract class Payment {
//     private String paymentId;
//     protected double amount;

//     public Payment(String paymentId, double amount) {
//         this.paymentId = paymentId;
//         this.amount = amount;
//     }

//     public String getPaymentId() { return paymentId; }
//     public double getAmount() { return amount; }

//     public abstract boolean processPayment();
// }

// // Cash Payment
// class CashPayment extends Payment {
//     private double cashTendered;

//     public CashPayment(String paymentId, double amount, double cashTendered) {
//         super(paymentId, amount);
//         this.cashTendered = cashTendered;
//     }

//     @Override
//     public boolean processPayment() {
//         if (cashTendered >= amount && amount > 0) {
//             double change = cashTendered - amount;
//             System.out.printf("Cash payment of $%.2f approved. Change returned: $%.2f%n", amount, change);
//             return true;
//         }
//         System.out.println("Cash payment failed: Insufficient cash tendered.");
//         return false;
//     }
// }

// // Credit Card Payment
// class CreditCardPayment extends Payment {
//     private String cardNumber;
//     private String cvv;

//     public CreditCardPayment(String paymentId, double amount, String cardNumber, String cvv) {
//         super(paymentId, amount);
//         this.cardNumber = cardNumber;
//         this.cvv = cvv;
//     }

//     @Override
//     public boolean processPayment() {
//         if (cardNumber != null && cardNumber.length() == 16 && cvv != null && cvv.length() == 3) {
//             System.out.printf("Credit Card ending in %s charged $%.2f.%n", cardNumber.substring(12), amount);
//             return true;
//         }
//         System.out.println("Credit Card payment failed: Invalid card details.");
//         return false;
//     }
// }

// // Mobile Payment
// class MobilePayment extends Payment {
//     private String phoneNumber;
//     private String provider;

//     public MobilePayment(String paymentId, double amount, String phoneNumber, String provider) {
//         super(paymentId, amount);
//         this.phoneNumber = phoneNumber;
//         this.provider = provider;
//     }

//     @Override
//     public boolean processPayment() {
//         if (phoneNumber != null && !phoneNumber.isEmpty() && amount > 0) {
//             System.out.printf("%s mobile payment of $%.2f confirmed for %s.%n", provider, amount, phoneNumber);
//             return true;
//         }
//         System.out.println("Mobile payment failed: Invalid phone number or amount.");
//         return false;
//     }
// }