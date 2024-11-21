package kickstart.Managment.Worker;

public class CustomerInfo {

    String username; 
    String email; 
    double balance;

    public CustomerInfo() {}

    public CustomerInfo(String username, String email, double balance) {
        this.username = username;
        this.email = email;
        this.balance = balance;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    
}
