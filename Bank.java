
class Bank {

    String bankName;
    int userId;
    String userName;
    long accountNumber;
    String accountType;
    double balance;

    Bank(String bankName, int userId, String userName, long accountNumber, String accountType, double balance) {
        this.bankName = bankName;
        this.userId = userId;
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    void displayBankDetails() {
        System.out.println("Bank Name:" + bankName);

    }

    void displayUserDetails() {
        System.out.println("User ID:" + userId);
        System.out.println("User Name:" + userName);

    }

    void displayAccountDetails() {
        System.out.println("Account Number:" + accountNumber);
        System.out.println("Account Type:" + accountType);
        System.out.println("Balance:" + balance);
    }

    String accountSummary() {
        String accountSummary = "Bank name: " + bankName
                + "\nUser Name: " + userName
                + "\nAccount number: " + accountNumber
                + "\nAccount Type: " + accountType
                + "\nBalance: " + balance;

        return accountSummary;
    }

    boolean hasMinimumBalance(double minimumBalance) {
        boolean res = false;
        if (balance >= minimumBalance) {
            res = true;
        }
        return res;
    }

}
