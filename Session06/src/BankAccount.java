public class BankAccount {

    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount() {
        this.accountNumber = "0000000000";
        this.ownerName = "Chưa xác định";
        this.balance = 0;
    }

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Số dư không hợp lệ!");
        }
    }

    public void deposit(double money) {
        if (money > 0) {
            balance += money;
            System.out.println("Nạp tiền thành công: " + money + " VNĐ");
        } else {
            System.out.println("Số tiền nạp không hợp lệ!");
        }
    }

    public void withdraw(double money) {
        if (money <= 0) {
            System.out.println("Số tiền rút không hợp lệ!");
        } else if (balance - money < 0) {
            System.out.println("Số dư không đủ để rút!");
        } else {
            balance -= money;
            System.out.println("Rút tiền thành công: " + money + " VNĐ");
        }
    }

    public void display() {
        System.out.println("-----------------------------------");
        System.out.println("Số TK: " + accountNumber);
        System.out.println("Name: " + ownerName);
        System.out.printf("Balance: %,.0f VNĐ%n", balance);
        System.out.println("-----------------------------------");
    }
}
