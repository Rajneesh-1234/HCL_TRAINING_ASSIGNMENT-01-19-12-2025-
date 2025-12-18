package hcltrainingassignment1.hcltrainingday5;

public class BankAccount {
    private String accountHolderName;
    private long accountNumber;
    private double balance;

    public BankAccount(String accountHolderName, long accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount)throws InvalidAmountException {
        if(amount<=0){
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }
        balance+=amount;
    }

    public void withdraw(double amount)throws InvalidAmountException, InsufficientBalanceException {
        if(amount<=0){
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }
        balance-=amount;
    }

    public double getBalance(){
        return balance;
    }

    public void displayAccountDetails(){
        System.out.println("---------ACCOUNT DETAILS--------");
        System.out.println("Account Holder Name : "+accountHolderName);
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Current Balance : "+balance);
        System.out.println("==============================================");
    }
}
