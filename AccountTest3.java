import java.util.Scanner;
public class AccountTest3 {
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    System.out.println("===  baking zizi ===");
    SavingAccount3 sa1 = new SavingAccount3();
    sa1.name = "zizi";
    sa1.balance = 1000;
    sa1.interestRate = 0.03; // 3% pertahun

    sa1.displayCustomer();
    sa1. deposit(500);
    sa1.withdraw(700);
    sa1.calcInterest(); // tambahkan bunga
    System.out.println("===========================");

    SavingAccount3 sa2 = new SavingAccount3();
    sa2.name = "jane";
    sa2.balance = 1000;
    sa2.interestRate = 0.03; // 3% pertahun

    sa2.displayCustomer();
    sa2. deposit(500);
    sa2.withdraw(700);
    sa2.calcInterest(); // tambahkan bunga
    System.out.println("===========================");

    System.out.println("Tabungan Anda");
    SavingsAccount4 e3 = new SavingsAccount4();
    e3.name = "zizi";
    e3.balance = 6000;
    
    System.out.println("name ; " + e3.name);
    System.out.println("Saldo Awal ;" + e3.balance);





}
}