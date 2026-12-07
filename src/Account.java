import java.util.Date;

public class Account {
    private int id;
    private double balance;
    private double annualInterestRate;
    private java.util.Date dateCreated = new Date();

    public Account(){
    }

    public Account(int id, double balance){
        this.id = id;
        this.balance = balance;
    }

    public double getMonthlyInterestRate(){
        return this.annualInterestRate / 12;
    }

    public double getMonthlyInterest(){
        return this.balance * (getMonthlyInterestRate() / 100);
    }

    public void withdraw(double amount){
        if (amount <= 0) {
            System.out.println("Withdrawal must be a positive amount!");
        } else if (amount > this.balance){
            System.out.println("Not enough fund to withdraw!");
        }
        this.balance -= amount;
        System.out.println("Withdrawal: " + amount + "$ \n" + "Balance: " + this.balance);
    }

    public void deposit(double amount){
        if (amount <= 0){
            System.out.println("Deposit must be a positive amount!");
        }
        this.balance += amount;
        System.out.println("Deposit: " + amount + "$ \n" + "Balance: " + this.balance);
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return this.balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }
}