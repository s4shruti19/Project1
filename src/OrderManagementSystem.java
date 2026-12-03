
import java.util.ArrayList;

// 1. Address Class
class Address {
    private String houseNumber;
    private String street;
    private String city;
    private int pincode;

    public Address(String houseNumber, String street,
                   String city, int pincode) {
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }

    public void displayAddress() {
        System.out.println("House Number: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("Pincode: " + pincode);
    }
}

// 2. Customer Class
class Customer {
    private int customerId;
    private String name;
    private Address address;

    public Customer(int customerId, String name,
                    Address address) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        address.displayAddress();
    }
}

// 3. Product Class
class Product {
    private int productId;
    private String productName;
    private double price;

    public Product(int productId, String productName,
                   double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public void displayProduct() {
        System.out.println(productId + " " +
                productName + " Rs." + price);
    }
}

// 4. Seller Class - Aggregation
class Seller {
    private String sellerName;
    private ArrayList<Product> products;

    public Seller(String sellerName,
                  ArrayList<Product> products) {
        this.sellerName = sellerName;
        this.products = products;
    }

    public void displayProducts() {
        System.out.println("Seller: " + sellerName);

        for (Product p : products) {
            p.displayProduct();
        }
    }
}

// 5. OrderItem Class
class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getItemTotal() {
        return product.getPrice() * quantity;
    }

    public void displayItem() {
        System.out.println(
                product.getProductName() +
                        " | Quantity: " + quantity +
                        " | Price: Rs." + product.getPrice() +
                        " | Total: Rs." + getItemTotal()
        );
    }
}

// 6. Order Class - Composition
class Order {
    private int orderId;
    private Customer customer;
    private ArrayList<OrderItem> items;

    public Order(int orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity) {
        OrderItem item = new OrderItem(product, quantity);
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getItemTotal();
        }

        return total;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        customer.displayCustomer();

        System.out.println("\nOrder Items:");

        for (OrderItem item : items) {
            item.displayItem();
        }

        System.out.println("Total Amount: Rs." +
                calculateTotal());
    }
}

// 7. Payment Interface
interface Payment {
    void pay(double amount);
}

// 8. Abstract Class - OnlinePayment
abstract class OnlinePayment {
    private String transactionId;
    private double amount;

    public OnlinePayment(String transactionId,
                         double amount) {
        System.out.println(
                "OnlinePayment constructor called"
        );

        this.transactionId = transactionId;
        this.amount = amount;
    }

    public void displayTransactionDetails() {
        System.out.println("Transaction ID: " +
                transactionId);
        System.out.println("Transaction Amount: Rs." +
                amount);
    }
}

// 9. Refundable Interface
interface Refundable {
    default void process() {
        System.out.println(
                "Refund is being processed"
        );
    }
}

// 10. Reversible Interface
interface Reversible {
    default void process() {
        System.out.println(
                "Payment reversal is being processed"
        );
    }
}

// 11. UpiPayment Class
class UpiPayment extends OnlinePayment
        implements Payment, Refundable, Reversible {

    public UpiPayment(String transactionId, double amount) {
        super(transactionId, amount);

        System.out.println(
                "UPI Payment constructor called"
        );
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment Method: UPI");
        System.out.println("Paid Amount: Rs." + amount);
        System.out.println("UPI Payment Successful");
    }

    @Override
    public void process() {
        System.out.println("UPI Payment Process:");

        Refundable.super.process();
        Reversible.super.process();
    }
}

// 12. CardPayment Class
class CardPayment extends OnlinePayment
        implements Payment {

    public CardPayment(String transactionId, double amount) {
        super(transactionId, amount);

        System.out.println(
                "Card Payment constructor called"
        );
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment Method: Card");
        System.out.println("Paid Amount: Rs." + amount);
        System.out.println("Card Payment Successful");
    }
}

// 13. Main Class
public class OrderManagementSystem {

    // Runtime Polymorphism
    public static void processPayment(Payment payment,
                                      double amount) {
        payment.pay(amount);
    }

    public static void main(String[] args) {

        // 1. Create Address
        Address address = new Address(
                "101", "MG Road", "Bengaluru", 560001
        );

        // 2. Create Customer
        Customer customer = new Customer(
                1, "Shruti", address
        );

        System.out.println("===== CUSTOMER DETAILS =====");
        customer.displayCustomer();

        // 3. Create Products
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mouse", 500);
        Product p3 = new Product(103, "Keyboard", 1200);

        // 4. Create Seller
        ArrayList<Product> products = new ArrayList<>();

        products.add(p1);
        products.add(p2);
        products.add(p3);

        Seller seller = new Seller("ABC Store", products);

        System.out.println("\n===== SELLER PRODUCTS =====");
        seller.displayProducts();

        // 5. Create Order
        Order order = new Order(1001, customer);

        // 6. Add Products to Order
        order.addProduct(p1, 1);
        order.addProduct(p2, 2);
        order.addProduct(p3, 1);

        // 7. Display Order
        System.out.println("\n===== ORDER DETAILS =====");
        order.displayOrder();

        // 8. Calculate Total
        double total = order.calculateTotal();

        // 9. UPI Payment
        System.out.println("\n===== UPI PAYMENT =====");

        Payment payment = new UpiPayment(
                "UPI1001", total
        );

        processPayment(payment, total);

        OnlinePayment onlinePayment =
                (OnlinePayment) payment;

        onlinePayment.displayTransactionDetails();

        // 10. Refund and Reversal
        System.out.println("\n===== REFUND / REVERSAL =====");

        UpiPayment upi = (UpiPayment) payment;
        upi.process();

        // 11. Card Payment Demonstration
        System.out.println("\n===== CARD PAYMENT =====");

        Payment card = new CardPayment(
                "CARD1002", 1500
        );

        processPayment(card, 1500);

        ((OnlinePayment) card)
                .displayTransactionDetails();
    }
}
