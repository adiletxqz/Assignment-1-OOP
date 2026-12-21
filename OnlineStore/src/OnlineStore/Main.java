package OnlineStore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Product laptop = new Product("Laptop", 450000.0, 5, true);
        Product mouse = new Product("Wireless Mouse", 12000.0, 15, true);
        Customer customer1 = new Customer("Bekzat Emenbayev", "beka@example.com", 500000.0, true);
        Order order1 = new Order(101, "Laptop", 1, 450000.0, false);

        System.out.println("=== Parameterized constructors ===");
        System.out.println(laptop.getName() + " | price: " + laptop.getPrice() + " | stock: " + laptop.getStockQuantity() + " | available: " + laptop.isAvailable());
        System.out.println(mouse.getName() + " | price: " + mouse.getPrice() + " | stock: " + mouse.getStockQuantity() + " | available: " + mouse.isAvailable());
        System.out.println(customer1.getFullName() + " | email: " + customer1.getEmail() + " | balance: " + customer1.getBalance() + " | vip: " + customer1.isVip());
        System.out.println("Order #" + order1.getOrderId() + " | " + order1.getProductName() + " x" + order1.getQuantity() + " | total: " + order1.getTotalPrice() + " | " + order1.getOrderStatus());

        Product customProduct = new Product();
        System.out.print("\nEnter product name: ");
        customProduct.setName(scanner.nextLine());

        System.out.print("Enter product price: ");
        customProduct.setPrice(scanner.nextDouble());

        System.out.print("Enter stock quantity: ");
        customProduct.setStockQuantity(scanner.nextInt());
        customProduct.setAvailable(customProduct.getStockQuantity() > 0);

        customer1.deposit(75000.0);
        double discounted = laptop.calculateDiscountedPrice(10.0);
        if (customer1.canAfford(discounted)) {
            customer1.setBalance(customer1.getBalance() - discounted);
            laptop.sell(1);
            order1.markAsPaid();
            System.out.println("Purchase successful! New balance: " + customer1.getBalance());
        } else {
            System.out.println("Not enough balance.");
        }

        System.out.println("Order #" + order1.getOrderId() + " status: " + order1.getOrderStatus());

        Product[] products = {laptop, mouse, customProduct};
        System.out.println("\n--- Product List ---");
        for (Product p : products) {
            System.out.println(
                    p.getName()
                            + " | Price: " + p.getPrice()
                            + " | Stock: " + p.getStockQuantity()
                            + " | Available: " + p.isAvailable()
            );
        }

        System.out.println("\nTotal products created: " + Product.getTotalProducts());

        scanner.close();
    }
}