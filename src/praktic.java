import java.util.ArrayList;
import java.util.List;

class Order {

    static class Item {
        String name;
        int quantity;
        double price;

        Item(String name, int quantity, double price) {
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        double getTotalPrice() {
            return quantity * price;
        }
    }

    private List<Item> items = new ArrayList<>();

    public void addItem(String name, int quantity, double price) {
        items.add(new Item(name, quantity, price));
    }

    public double calculateTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }
}

interface IPayment {
    void processPayment(double amount);
}

class CreditCardPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Оплата банковской картой: " + amount);
    }
}

class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Оплата через PayPal: " + amount);
    }
}

class BankTransferPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Оплата банковским переводом: " + amount);
    }
}

interface IDelivery {
    void deliver(Order order);
}

class CourierDelivery implements IDelivery {
    public void deliver(Order order) {
        System.out.println("Заказ доставлен курьером");
    }
}

class PostDelivery implements IDelivery {
    public void deliver(Order order) {
        System.out.println("Заказ доставлен почтой");
    }
}

class PickUpPointDelivery implements IDelivery {
    public void deliver(Order order) {
        System.out.println("Заказ доставлен в пункт выдачи");
    }
}

interface INotification {
    void sendNotification(String message);
}

class EmailNotification implements INotification {
    public void sendNotification(String message) {
        System.out.println("Email-уведомление: " + message);
    }
}

class SmsNotification implements INotification {
    public void sendNotification(String message) {
        System.out.println("SMS-уведомление: " + message);
    }
}

interface Discount {
    double apply(double amount);
}

class PercentageDiscount implements Discount {
    public double apply(double amount) {
        return amount * 0.9;
    }
}

class NoDiscount implements Discount {
    public double apply(double amount) {
        return amount;
    }
}

class DiscountCalculator {
    private Discount discount;

    public DiscountCalculator(Discount discount) {
        this.discount = discount;
    }

    public double calculate(double amount) {
        return discount.apply(amount);
    }
}

public class praktic {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem("Саксофон", 1, 200_000);
        order.addItem("Скрипка", 1, 100_000);

        double total = order.calculateTotal();

        DiscountCalculator discountCalculator =
                new DiscountCalculator(new PercentageDiscount());

        double finalPrice = discountCalculator.calculate(total);

        IPayment payment = new PayPalPayment();
        payment.processPayment(finalPrice);

        IDelivery delivery = new CourierDelivery();
        delivery.deliver(order);

        INotification notification = new EmailNotification();
        notification.sendNotification("Ваш заказ успешно обработан");
    }
}


