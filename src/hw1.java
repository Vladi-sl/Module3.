public class hw1 {
//    public class Order
//    {
//        public string ProductName { get; set; }
//        public int Quantity { get; set; }
//        public double Price { get; set; }
//
//        public double CalculateTotalPrice()
//        {
//            // Рассчет стоимости с учетом скидок
//            return Quantity * Price * 0.9;
//        }
//
//        public void ProcessPayment(string paymentDetails)
//        {
//            // Логика обработки платежа
//            Console.WriteLine("Payment processed using: " + paymentDetails);
//        }
//
//        public void SendConfirmationEmail(string email)
//        {
//            // Логика отправки уведомления
//            Console.WriteLine("Confirmation email sent to: " + email);
//        }
//    }


//    public class Order {
//
//        private String productName;
//        private int quantity;
//        private double price;
//
//        public Order(String productName, int quantity, double price) {
//            this.productName = productName;
//            this.quantity = quantity;
//            this.price = price;
//        }
//
//        public double calculateTotalPrice() {
//            // расчет стоимости с учетом скидки
//            return quantity * price * 0.9;
//        }
//
//        public void processPayment(String paymentDetails) {
//            // обработка платежа
//            System.out.println("Payment processed using: " + paymentDetails);
//        }
//
//        public void sendConfirmationEmail(String email) {
//            // отправка уведомления
//            System.out.println("Confirmation email sent to: " + email);
//        }
//    }

    class Order {
        private String productName;
        private int quantity;
        private double price;

        public Order(String productName, int quantity, double price) {
            this.productName = productName;
            this.quantity = quantity;
            this.price = price;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getPrice() {
            return price;
        }
    }

    class PriceCalculator {
        public double calculateTotalPrice(Order order) {
            return order.getQuantity() * order.getPrice() * 0.9;
        }
    }

    class PaymentProcessor {
        public void processPayment(String paymentDetails) {
            System.out.println("Payment processed using: " + paymentDetails);
        }
    }

    class EmailService {
        public void sendConfirmationEmail(String email) {
            System.out.println("Confirmation email sent to: " + email);
        }
    }

}
