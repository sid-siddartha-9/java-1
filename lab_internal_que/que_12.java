class Account
{
    protected String accountHolder;
    protected String accountNumber;
    protected double balance;

    public Account(String accountHolder,String accountNumber,double balance)
    {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amt)
    {
        balance = balance + amt;
    }

    void credit(double amt)
    {
        if(amt > balance)
            System.out.println("Insufficient FUNDS");
        else
            balance = balance - amt;
    }
    void display()
    {
        System.out.println("Account holder : "+accountHolder);
        System.out.println("Account number : "+accountNumber);
        System.out.println("balanace : "+balance);
    }
}

class savingsAccount extends Account 
{
    private double interestRate;
    public savingsAccount(String accountHolder,String accountNumber,double balance,double interestRate)
    {
        super(accountHolder, accountNumber, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    void display()
    {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
public class que_12 {
    public static void main(String[] args) {
        Account a = new Account("siddartha","987629",90);
        savingsAccount savings = new savingsAccount("987654321", "Jane Smith", 2000.0, 5.0);
        // Display initial account details
        savings.display();

        // Deposit amount
        savings.deposit(500.0);
        savings.display();

        // Add interest
        savings.addInterest();
        savings.display();
        
    }
}
