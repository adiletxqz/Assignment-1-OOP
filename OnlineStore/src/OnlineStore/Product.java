package OnlineStore;

public class Product {
    private String name;
    private double price;
    private int stockQuantity;
    private boolean available;
    private static int totalProducts = 0;

    public Product() {
        totalProducts++;
    }

    public Product(String name, double price, int stockQuantity, boolean available) {
        this.name = name;
        setPrice(price);
        setStockQuantity(stockQuantity);
        this.available = available && this.stockQuantity > 0;
        totalProducts++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity >= 0) {
            this.stockQuantity = stockQuantity;
            if (this.stockQuantity == 0) {
                this.available = false;
            }
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available && this.stockQuantity > 0;
    }

    public double calculateDiscountedPrice(double percent) {
        if (percent <= 0 || percent >= 100) {
            return price;
        }
        return price * (1 - percent / 100.0);
    }

    public void sell(int amount) {
        if (amount > 0 && amount <= stockQuantity) {
            stockQuantity -= amount;
            if (stockQuantity == 0) {
                available = false;
            }
        }
    }

    public static int getTotalProducts() {
        return totalProducts;
    }
}
