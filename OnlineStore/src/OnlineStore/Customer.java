package OnlineStore;

public class Customer {
    private String fullName;
    private String email;
    private double balance;
    private boolean vip;

    public Customer(){

    }

    public Customer(String fullName, String email, double balance, boolean vip){
        this.fullName = fullName;
        setEmail(email);
        setBalance(balance);
        this.vip = vip;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(email != null && email.contains("@")){
            this.email = email;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if(balance >= 0) {
            this.balance = balance;
        }
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public boolean canAfford(double amount) {
        return amount >= 0 && balance >= amount;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

}