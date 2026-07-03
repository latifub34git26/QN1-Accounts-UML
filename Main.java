public class Main {
    public static void main(String[] args) {
        System.out.println("=== Community Bank Account System ===");
        
        Customer john = new Customer("John Smith");
        
        SavingsAccount savings = new SavingsAccount("SA001", 1000.00, 5.0);
        CurrentAccount current = new CurrentAccount("CA001", 500.00, 200.00);
        
        john.addAccount(savings);
        john.addAccount(current);
        
        System.out.println("\n--- Making Deposits ---");
        savings.deposit(200.00);
        current.deposit(100.00);
        System.out.println("Deposited £200 to savings, £100 to current");
        
        System.out.println("\n--- Testing Withdrawals ---");
        System.out.println("Withdraw £300 from savings: " + 
                          (savings.withdraw(300) ? "Success" : "Failed"));
        System.out.println("Withdraw £700 from current: " + 
                          (current.withdraw(700) ? "Success" : "Failed"));
        
        System.out.println("\n--- Adding Interest ---");
        System.out.println("Savings balance before interest: £" + savings.getBalance());
        savings.addInterest();
        System.out.println("Savings balance after 5% interest: £" + savings.getBalance());
        
        System.out.println("\n--- Account Statements ---");
        System.out.println(savings.generateStatement());
        System.out.println();
        System.out.println(current.generateStatement());
        
        System.out.println("\n--- Customer Summary ---");
        // CHANGE THIS LINE - remove getName() and just use "John Smith" directly
        System.out.println("Customer: John Smith");
        System.out.println("Total Worth: £" + String.format("%.2f", john.totalWorth()));
    }
}