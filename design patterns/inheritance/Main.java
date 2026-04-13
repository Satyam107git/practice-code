/**
 * Main class to demonstrate the DebitCard and CreditCard (OOPS concepts).
 * NOTE: This file should be placed OUTSIDE the OOPS folder. 
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Demonstrating Polymorphism and Inheritance ---");

        // // 1. Create a Debit Card instance
        // DebitCard myDebit = new DebitCard("4000-1234-5678-9012", "Alice Johnson", 1500.00);
        // myDebit.displayCardInfo();

        // // Perform debit transactions
        // myDebit.processTransaction(500.00);
        // myDebit.processTransaction(1200.00); // Should fail (1500 - 500 = 1000 left)
        // myDebit.displayCardInfo();

        // // 2. Create a Credit Card instance
        // CreditCard myCredit = new CreditCard("5000-9876-5432-1098", "Bob Smith", 5000.00);
        // myCredit.displayCardInfo();

        // // Perform credit transactions
        // myCredit.processTransaction(2000.00);
        // myCredit.processTransaction(3500.00); // Should fail (5000 - 2000 = 3000 left)
        // myCredit.displayCardInfo();

        // // 3. Demonstrate Polymorphism (using the Card parent type)
        // System.out.println("\n--- Polymorphism Example ---");
        // // We can treat both child objects as the parent Card type
        // Card card1 = myDebit;
        // Card card2 = myCredit;

        // // The correct processTransaction method is called based on the actual object type
        // card1.processTransaction(20.00);
        // card2.processTransaction(50.00);
    }
}