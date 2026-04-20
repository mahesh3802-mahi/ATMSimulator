import java.util.*;
public class ATMSimulator {
		    static long accountNumber;
		    static int pin;
		    static double balance;
		    static boolean accountCreated = false;

		    static Scanner sc = new Scanner(System.in);
		    public static void createAccount() {
		        if (accountCreated) {
		            System.out.println("Account already exists!");
		            return;
		        }

		        System.out.print("Enter Account Number: ");
		        accountNumber = sc.nextLong();

		        System.out.print("Create 4-digit PIN: ");
		        pin = sc.nextInt();

		        System.out.print("Enter Initial Balance: ");
		        balance = sc.nextDouble();

		        accountCreated = true;
		        System.out.println("Account created successfully!");
		    }
		    public static boolean login() {
		        System.out.print("Enter Account Number: ");
		        long acc = sc.nextLong();

		        if (acc == accountNumber) {
		            return true;
		        } else {
		            System.out.println("Invalid Account Number!");
		            return false;
		        }
		    }
		    public static boolean verifyPin() {
		        System.out.print("Enter PIN: ");
		        int entered = sc.nextInt();

		        if (entered == pin) {
		            return true;
		        } else {
		            System.out.println("Wrong PIN!");
		            return false;
		        }
		    }
		    public static void checkBalance() {
		        System.out.println("Balance: " + balance);
		    }
		    public static void deposit() {
		        System.out.print("Enter amount: ");
		        double amt = sc.nextDouble();

		        if (amt > 0) {
		            balance += amt;
		            System.out.println("Deposit Successful!");
		        } else {
		            System.out.println("Invalid amount!");
		        }
		    }
		    public static void withdraw() {
		        if (!verifyPin()) return;

		        System.out.print("Enter amount: ");
		        double amt = sc.nextDouble();

		        if (amt > 0 && amt <= balance) {
		            balance -= amt;
		            System.out.println("Withdraw Successful!");
		        } else {
		            System.out.println("Insufficient balance!");
		        }
		    }
		    public static void changePin() {
		        if (!verifyPin()) return;

		        System.out.print("Enter new PIN: ");
		        pin = sc.nextInt();
		        System.out.println("PIN changed successfully!");
		    }

		    public static void main(String[] args) {

		        int choice;

		        do {
		            System.out.println("\n--- ATM SYSTEM ---");
		            System.out.println("1. Create Account");
		            System.out.println("2. Login");
		            System.out.println("3. Exit");
		            System.out.print("Enter choice: ");

		            choice = sc.nextInt();

		            switch (choice) {

		                case 1:
		                    createAccount();
		                    break;

		                case 2:
		                    if (!accountCreated) {
		                        System.out.println("Create account first!");
		                        break;
		                    }

		                    if (!login()) break;

		                    int ch;
		                    do {
		                        System.out.println("\n--- ATM MENU ---");
		                        System.out.println("1. Balance");
		                        System.out.println("2. Deposit");
		                        System.out.println("3. Withdraw (PIN required)");
		                        System.out.println("4. Change PIN");
		                        System.out.println("5. Logout");

		                        ch = sc.nextInt();

		                        switch (ch) {
		                            case 1: checkBalance(); 
		                            break;
		                            case 2: deposit(); 
		                            break;
		                            case 3: withdraw(); 
		                            break;
		                            case 4: changePin(); 
		                            break;
		                            case 5: System.out.println("Logged out"); 
		                            break;
		                            default: System.out.println("Invalid choice!");
		                        }

		                    } 
		                    while (ch != 5);
		                    break;

		                case 3:
		                    System.out.println("Thank you!");
		                    break;

		                default:
		                    System.out.println("Invalid choice!");
		            }

		        } 
		        while (choice != 3);
		    }

	}
