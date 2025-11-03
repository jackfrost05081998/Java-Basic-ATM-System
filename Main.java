import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pinacc = 123456;
        double balance = 1000.0;

        System.out.println();
        System.out.println("Please insert your card..");
        System.out.print("Enter PIN:");
        int pin = sc.nextInt();

        if (pin == pinacc) {
            int choices;

            do {
                System.out.println("What would you like to do? \n");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit ");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Cancel Transaction");
                System.out.println("");
                System.out.print("Enter the chosen option: ");
                choices = sc.nextInt();
                System.out.println();

                if (choices == 1) {
                    System.out.println("Your balance is: " + balance + "\t\n");
                }
                else if (choices == 2) {
                        System.out.print("Enter amount: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Amount has been deposited. \n New balance: " + balance + "\n");
                    } else {
                        System.out.println("Amount is invalid." + "\n");
                    }
                }
                else if (choices == 3) {
                    System.out.print("Enter the amount you want to withdraw: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Withdraw has been successful. \n New balance: " + balance + "\n");
                    }
                }
                else if (choices == 4) {
                    System.out.println("Thank you for choosing ATM.");
                }
            }while (choices != 4);
        }  else {
            System.out.println("Invalid, please try again.");
        }
    }
}
