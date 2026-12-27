// NAME: NAADAAR SAMUEL MAAMENIENO 
// ID: 22439321


public class MomoWallet { 

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MomoWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || phoneNumber.charAt(0) != '0' || phoneNumber.length() != 10 || pin.length() != 4) {
            throw new IllegalArgumentException();
        } 

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.err.println("Invalid amount to be deposited.");
            return false;
        }

        this.balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {

        if (pin == null || !pin.equals(this.pin)) {
            System.err.println("Invalid pin number");
            return false;
        }

        if (amount <= 0 || amount > this.balance) {
            System.err.println("Invalid amount to withdraw");
            return false;
        }

        if (amount + this.withdrawnToday > DAILY_LIMIT) {
            System.err.println("Amount exceeds daily limit");
            return false;
        }

        this.withdrawnToday += amount;
        this.balance -= amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MomoWallet to, double amount, String pin) {

        if (to == null || to == this || amount <= 0 || !pin.equals(this.pin)) return false;

        if (this.withdraw(amount, pin)) {
            to.deposit(amount);
            return true;
        }

        return false;
    }


    public boolean changePin(String oldPin, String newPin) {

        if (oldPin != null && oldPin.equals(this.pin) && newPin != null && newPin.length() == 4) {
            this.pin = newPin;
            return true;
        }

        return false;
    }


    public String getOwnerName() {
        return this.ownerName;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public int getTransactionCount() {
        return this.transactionCount;
    }

    public String getMaskedPhone() {
        StringBuilder temp = new StringBuilder(this.phoneNumber);

        temp.replace(3, 7, "****");

        String maskedPhone = temp.toString();

        return maskedPhone;
    }


    @Override
    public String toString() {
        return "%s (%s): GHS %.2f".formatted(this.ownerName, this.getMaskedPhone(), this.balance);
    }
}