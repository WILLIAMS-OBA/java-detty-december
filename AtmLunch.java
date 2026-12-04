import java.util.Scanner;

public class AtmLunch {

    public static void main(String[] args) {
        Scanner williams = new Scanner(System.in);
        double balance = 10000; 

        System.out.println("=== WELCOME TO WILLIAMS ATM ===");

        while (true) {
            showMenu();
            int choice = williams.nextInt();

            if (choice == 1) {
                checkBalance(balance);

            } else if (choice == 2) {
                System.out.print("How much to withdraw? ");
                double amount = williams.nextDouble();
                balance = withdraw(balance, amount); 

            } else if (choice == 3) {
                System.out.print("How much to deposit? ");
                double amount = williams.nextDouble();
                balance = deposit(balance, amount); 

            } else if (choice == 4) {
                System.out.println("Thank you! Goodbye!");
                break; 

            } else {
                System.out.println("Invalid choice! Choose 1-4");
            }
        }
        
    }
    
    
    
    
    public static void showMenu() {
    	System.out.println();
        System.out.println("--- MENU ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Exit");
        System.out.print("Choose 1-4: ");
    }
    
    
    
    
    
    
    public static void checkBalance(double balance) {
        System.out.println("Your balance is: " + balance);
    }

    
    
      public static double withdraw(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Enter more than 0");
        }
        
        else if (amount > balance) 
            System.out.println("Insufficient funds! Your balance is " + balance);

        
        balance = balance - amount;
        System.out.println("Withdraw successful!  " );
        System.out.println("New balance: " + balance);
        return balance;
    }

    
    
    
        public static double deposit(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Enter more than 0");
            return balance;
        }
        balance = balance + amount;
        System.out.println("Deposit successful! You added " + amount);
        System.out.println("New balance: ₦" + balance);
        return balance;
    }
    
    
    
    
    
    
    
    
    
    
    }
