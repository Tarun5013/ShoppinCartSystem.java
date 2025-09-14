import java.util.ArrayList;
import java.util.Scanner;

// Encapsulated Product class
class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public double getTotalPrice() {
        return price * quantity;
    }
}

// Polymorphic Discount base class
abstract class Discount {
    public abstract double applyDiscount(double total, ArrayList<Product> products);
}

// Festive Discount (10% off total)
class FestiveDiscount extends Discount {
    public double applyDiscount(double total, ArrayList<Product> products) {
        return total * 0.9; // 10% off
    }
}

// Bulk Discount (20% off if quantity > 5 for any item)
class BulkDiscount extends Discount {
    public double applyDiscount(double total, ArrayList<Product> products) {
        boolean bulkEligible = false;
        for (Product p : products) {
            if (p.getQuantity() > 5) {
                bulkEligible = true;
                break;
            }
        }
        return bulkEligible ? total * 0.8 : total;
    }
}

// Payment interface
interface Payment {
    void pay(double amount);
}

// Cash payment implementation
class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.printf("Total Amount Payable: %.2f\n", amount);
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        // Input: Number of products
        int n = Integer.parseInt(sc.nextLine());

        // Input: Product details
        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String name = parts[0];
            double price = Double.parseDouble(parts[1]);
            int qty = Integer.parseInt(parts[2]);
            cart.add(new Product(name, price, qty));
        }

        // Input: Discount type
        String discountType = sc.nextLine().toLowerCase();

        // Calculate total
        double total = 0;
        for (Product p : cart) {
            System.out.printf("Product: %s, Price: %.2f, Quantity: %d\n",
                              p.getName(), p.getPrice(), p.getQuantity());
            total += p.getTotalPrice();
        }

        // Apply discount using polymorphism
        Discount discount;
        if (discountType.equals("festive")) {
            discount = new FestiveDiscount();
        } else {
            discount = new BulkDiscount();
        }

        double discountedTotal = discount.applyDiscount(total, cart);

        // Payment
        Payment payment = new CashPayment();
        payment.pay(discountedTotal);
    }
}
