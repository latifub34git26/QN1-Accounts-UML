import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private List<Account> accounts;
    
    public Customer(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }
    
    // ADD THIS METHOD - fixes the error!
    public String getName() {
        return name;
    }
    
    public void addAccount(Account a) {
        accounts.add(a);
    }
    
    public double totalWorth() {
        double total = 0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        return total;
    }
}