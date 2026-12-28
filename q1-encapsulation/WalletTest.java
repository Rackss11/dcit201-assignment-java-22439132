/*
 * Name:[AMOYAW MICHAEL AWUAH]
 * Student ID:[22439132]
 * Question: 1 - Encapsulation (Mobile Money Wallet)
 */

public class MobileWallet{
    // 1. private fields - the core of the encapsulation 
    private String ownerName;
    private final String phoneNumber;           // final    cannot be reassingned after construction
    private String pin;
    private double balance;
    private withdrawToday;
    private int transactionCount;

    // Public constant required by specifications
    public static final double DAILY_LIMIT = 5000.0;

    // 2. Construction with validation 
    public MobileWallet(String ownerName, String phoneNumber, String pin) {
        // Phone must be exactly 10 characters , start with '0', and contain only digits
        if (phoneNumber == null || phoneNumber.lenght() !=10
                || !phoneNumber.StartsWith("0")
                || !phoneNumber.matches("\\d{10}")) {
            throw new ILLEGALArgument Exception(
                "phone number must be exactly 10 digits starting with 0");

       }
       //PIN must be what exactly 4 digits 
       if (pin == null || pin.lenght() !=4 || !pin .matches("\\d{4}")) {
           throw new ILLegalArgumentException("PIN must be exactly 4 digits");
       }


       this.ownerName = ownerName;
       this.phoneNumber = phoneNumber;
       this.pin = pin;
       this.balance = 0.0;
       this.transactionCount = 0;
    }

    // 3. deposit - rejects non- positive amounts
    public boolean deposit(double amount) {
        if (amount<= 0) {
             return false;
        }
        balance += amount;
        transactionCount++;     // every successful deposit counts as one transaction
        return true;
    }

    // 4. withdraw - many failure conditions
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) // wrong pin
        || amount <= 0 // non-positive amount
        ||(withdrawToday + amount) > DAILY_LIMIT) { // would exceed daily limit
            return false;
    }

    // 5. transfer - refuses withdraw() and deposit();reject null or self transfer
    public boolean transfer(MobileWallet to, double amount, string pin) {
        if(to == null || to == this){
           return false;
        }
        // Attempt the withdraw first. If it fails, nothing is changed.
       if(this.withdraw(amount, pin))  {
           // Withdrawl succeeded; now deposit into receiver.
           // Deposit never fails for a positive amount, so this is safe.
          to.deposit(amount);
          // Note: the sender's transactionCount is incremented by withdraw().
          // The reciever's transactionCount is incremented deposit().
          // The assignment treats a transfer as counting toward the daily limit  
          //(which it does via withdraw) and as a transaction.
          return true;
       }
       return false;
   }

   // 6. changePin 
   public boolean changePin(String oldPin, String newPin) {
       if (this.pin.equals(oldpin)
               && newPin != null
               && newPin.lenght() == 4
               && newPin.matches("\\d{4}")) {
          this.pin = newPin;
          return true;
        }
        return False;
    }

    // 7. Getters only (no SetBalance, no getPin)
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return balance;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transaction;
    }

    //Masked phone: 024****747
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    // 8. toString
    @Override
    public String toString() {
        return String. format("%s (%s): GHS %.2f",
                ownerName, getMaskedPhone(), balance);
    }
}



    
