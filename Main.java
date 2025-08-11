//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;

        do {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Add Savings Account");
            System.out.println("2. Add Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Add Interest (Savings Account)");
            System.out.println("7. Transfer Funds");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String sAccNum = sc.next();
                    System.out.print("Enter Account Holder: ");
                    String sHolder = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double sBalance = sc.nextDouble();
                    System.out.print("Enter Interest Rate: ");
                    double rate = sc.nextDouble();
                    bank.addAccount(new SavingsAccount(sAccNum, sHolder, sBalance, rate));
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    String cAccNum = sc.next();
                    System.out.print("Enter Account Holder: ");
                    String cHolder = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double cBalance = sc.nextDouble();
                    System.out.print("Enter Overdraft Limit: ");
                    double odLimit = sc.nextDouble();
                    bank.addAccount(new CurrentAccount(cAccNum, cHolder, cBalance, odLimit));
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String dAccNum = sc.next();
                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();
                    Account depAcc = bank.findAccount(dAccNum);
                    if (depAcc != null) depAcc.deposit(depAmt);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String wAccNum = sc.next();
                    System.out.print("Enter Withdraw Amount: ");
                    double wAmt = sc.nextDouble();
                    Account wAcc = bank.findAccount(wAccNum);
                    if (wAcc != null) wAcc.withdraw(wAmt);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    String bAccNum = sc.next();
                    Account bAcc = bank.findAccount(bAccNum);
                    if (bAcc != null) bAcc.checkBalance();
                    break;

                case 6:
                    System.out.print("Enter Savings Account Number: ");
                    String iAccNum = sc.next();
                    Account iAcc = bank.findAccount(iAccNum);
                    if (iAcc instanceof SavingsAccount) {
                        ((SavingsAccount) iAcc).addInterest();
                    } else {
                        System.out.println("Not a Savings Account!");
                    }
                    break;

                case 7:
                    System.out.print("Enter From Account Number: ");
                    String fromAcc = sc.next();
                    System.out.print("Enter To Account Number: ");
                    String toAcc = sc.next();
                    System.out.print("Enter Transfer Amount: ");
                    double tAmt = sc.nextDouble();
                    bank.transferfund(fromAcc, toAcc, tAmt);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }
}