
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter bank name: ");
        String bankName = scanner.nextLine();

        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // consume pending newline

        System.out.print("Enter user name: ");
        String userName = scanner.nextLine();

        System.out.print("Enter account number: ");
        long accountNumber = scanner.nextLong();
        scanner.nextLine(); // consume pending newline

        System.out.print("Enter account type: ");
        String accountType = scanner.nextLine();

        System.out.print("Enter opening balance: ");
        double openingBalance = scanner.nextDouble();

        Bank bank = new Bank(userId, userName, accountNumber, openingBalance);

        bank.bankName = bankName;
        bank.accountType = accountType;

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();

        String summary = bank.accountSummary();
        System.out.println(summary);

        System.out.print("Enter required minimum balance: ");
        double minimumBalance = scanner.nextDouble();

        boolean hasMinBalance = bank.hasMinimumBalance(minimumBalance);

        if (hasMinBalance) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        scanner.close();
    }
}
