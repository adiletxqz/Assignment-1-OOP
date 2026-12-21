package OnlineStore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Product laptop = new Product("Laptop", 450000.0, 5, true);
        Product  mouse = new Product("Wirelles Mouse", 12000.0, 15, true);
        Customer customer1 = new Customer("Bekzat Emenbayev", "beka@example.com", 500000.0, true);
        Order order1 = new Order(101, "Laptop", 1, 450000.0, false);

        Product customProduct = new Product();
        System.out.print("Enter product name: ");
        customProduct.setName(scanner.nextLine());

        System.out.print("Enter product price: ");
        customProduct.setPrice(scanner.nextDouble());

        System.out.print("Enter stock quantity: ");
        customProduct.setStockQuantity(scanner.nextInt());
        customProduct.setAvailable(customProduct.getStockQuantity() > 0);

        System.out.println("n--- Before update (Customer) ---");
        System.out.println(customer1.getFullName() + "Balance: " + customer1.getBalance());

        customer1.deposit(75000.0);
        customer1.setVip(true);

        System.out.println("--- After update (Customer) ---");
        System.out.println(customer1.getFullName() + " | Balance: " + customer1.getBalance() + " | VIP: " + customer1.isVip());

        // 4. Test non-static methods
        double discounted = laptop.calculateDiscountedPrice(10.0);
        System.out.println("\nLaptop with 10% discount: " + discounted);
        System.out.println("Can customer afford it? " + customer1.canAfford(discounted));

        laptop.sell(1);
        System.out.println("Laptop stock after sale: " + laptop.getStockQuantity());

        System.out.println("Order #" + order1.getOrderId() + " status: " + order1.getOrderStatus());
        order1.markAsPaid();
        System.out.println("Order #" + order1.getOrderId() + " status after payment: " + order1.getOrderStatus());

        // 5. Array of 3 Product objects and loop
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

        // 6. Static method called via class name
        System.out.println("\nTotal products created: " + Product.getTotalProducts());

        scanner.close();
    }


}