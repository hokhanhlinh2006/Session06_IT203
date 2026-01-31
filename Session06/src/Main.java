public class Main {
    public static void main(String[] args) {

        BankAccount tung = new BankAccount( accountNumber:"838683868386 , ownerName "Tùng
               
        );

        BankAccount acc2 = new BankAccount(

        );

        System.out.println("=== Trước giao dịch ===");
        acc1.display();
        acc2.display();

        acc1.deposit(20_000_000);
        acc1.withdraw(50_000_000);

        acc2.withdraw(10_000_000);
        acc2.deposit(2_000_000);

        // In thông tin sau giao dịch
        System.out.println("\n=== Sau giao dịch ===");
        acc1.display();
        acc2.display();
    }
}
