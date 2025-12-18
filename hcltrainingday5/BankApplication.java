package hcltrainingassignment1.hcltrainingday5;

import java.util.Scanner;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("************** BANK ACCOUNT CREATION ******************");
        System.out.println("Enter Account Holder Name: ");
        String name=sc.nextLine();

        System.out.println("Enter Account Number: ");
        long accNum=sc.nextLong();

        System.out.println("Enter Initial Balance: ");
        double initialBal=sc.nextDouble();

        BankAccount account=new BankAccount(name,accNum,initialBal);
        System.out.println("\nAccount Successfully Created!!!");

        while (true){
            System.out.println("\n==================MENU===================");
            System.out.println("1. Deposit Amount");
            System.out.println("2. Withdraw Amount");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Exit");
            System.out.println("Enter Your Choice: ");
            int choice=sc.nextInt();
            try{
                switch (choice){
                    case 1:
                        System.out.println("Enter Deposit Amount: ");
                        double depAmt=sc.nextDouble();
                        account.deposit(depAmt);
                        System.out.println("Amount Deposited Successfully!");
                        break;
                    case 2:
                        System.out.println("Enter Withdrawal Amount: ");
                        double wAmt=sc.nextDouble();
                        account.withdraw(wAmt);
                        System.out.println("Amount Withdrawn Successfylly");
                        break;
                    case 3:
                        System.out.println("Available Balance: "+account.getBalance());
                        break;
                    case 4:
                        account.displayAccountDetails();
                        break;
                    case 5:
                        System.out.println("Thank You! Visit Again.");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }
            }catch (InvalidAmountException | InsufficientBalanceException e){
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
}
