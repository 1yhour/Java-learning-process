public class BankAccount {
    private String accountHolder;
    private double balance;
    private int accountNumber;
    public BankAccount(int accountNumber, String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Initial balance cannot be negative. Setting to 0.");
            this.balance = 0;
        }
    }
    void depositMoney(double amount){
        if (amount > 0){
            balance+=amount;    //balance = balance + amount;
        }
        else{
            System.out.println(" deposit amount must be positive.");
        }
    }
    public void displayBalance() {
        System.out.println(accountHolder + "'s balance: $" + balance);
    }

    public static void main(String[] args) {// Create objects using constructor
        BankAccount account1 = new BankAccount(1234,"John", 1000.50);
        BankAccount account2 = new BankAccount(5678,"Jane", -500);
        BankAccount account3 = new BankAccount(8901,"John",2000);
        account3.depositMoney(1000);
        account1.depositMoney(1000);
        
        account1.displayBalance();
        account2.displayBalance();
        account3.displayBalance();
    }
}