class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException() {
        super("Insufficient balance in account!");
    }
    public InsufficientBalanceException(String message) {
        super(message);
    }

}
class DailyLimitExceededException extends Exception {
    public DailyLimitExceededException() {
        super("Transaction amount exceeds daily limit!");
    }
    public DailyLimitExceededException(String message) {
        super(message);
    }
}
class InvalidAccountException extends Exception {
    public InvalidAccountException() {
        super("Invalid account number!");
    }
    public InvalidAccountException(String message) {
        super(message);
    }
}

public class OnlineTransactionSystem {

    private static double balance = 5000.0;
    private static double dailyLimit = 2000.0;
    private static String validAccountNumber="ACC12367";

    public static void processTransaction(String accountnumber, double amount)
            throws InsufficientBalanceException, DailyLimitExceededException, InvalidAccountException {
        if (!accountnumber.equals(validAccountNumber)) {
            throw new InvalidAccountException("Invalid account number: " + validAccountNumber);
        }
        if (amount > dailyLimit) {
            throw new DailyLimitExceededException("Transaction exceeds daily limit of $" + dailyLimit);
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance! current balance : $"+ balance);
        } 

        balance -= amount;
        System.out.println("Transaction of $" + amount + " successful.\n Remaining balance: $" + balance);
    } 
    public static void main(String[] args) {
        try {
            processTransaction("WRONG123", 1000);    
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("------------------------");

        try {
           processTransaction(validAccountNumber, 2500); 
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("------------------------");
        try {
           processTransaction(validAccountNumber, 6000); 
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("------------------------");

        try {
           processTransaction(validAccountNumber, 1500); 
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
