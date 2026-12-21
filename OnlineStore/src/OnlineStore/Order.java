package OnlineStore;

public class Order {
    private int orderId;
    private  String productName;
    private int quantity;
    private double totalPrice;
    private boolean paid;

    public Order(){
        this.orderId = 0;
        this.productName = "Unknown";
        this.quantity = 1;
        this.totalPrice = 0.0;
        this.paid = false;
    }

    public Order(int orderId, String productName, int quantity, double totalPrice, boolean paid) {
        this.orderId = orderId;
        this.productName = productName;
        setQuantity(quantity);
        setTotalPrice(totalPrice);
        this.paid = paid;

    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if(quantity > 0){
            this.quantity = quantity;
        }
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        if(totalPrice  >= 0){
            this.totalPrice = totalPrice;
        }

    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getOrderStatus(){
        return paid ? "Paid" : "Pending payment";
    }

    public void markAsPaid(){
        if(!paid){
            paid = true;
        }
    }
}
