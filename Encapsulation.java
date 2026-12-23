
class Bank {

    private String name;
    private int accountno;
    private int bankbalance;
    private int pin;

    // Constructor
    public Bank(String name, int accountno,
                int bankbalance, int pin) {

        this.name = name;
        this.accountno = accountno;
        this.bankbalance = bankbalance;
        this.pin = pin;
    }

    // Getter and Setter methods

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAccountNO() {
        return accountno;
    }

    public void setAccountNo(int accountno) {
        this.accountno = accountno;
    }

    public int getBankBalance() {
        return bankbalance;
    }

    public void setBankBalance(int bankbalance) {
        if (bankbalance >= 0) {
            this.bankbalance = bankbalance;
        }
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    // Display method

    void display() {
        System.out.println("Name : " + name);
        System.out.println("AccountNo : " + accountno);
        System.out.println("BankBalance : " + bankbalance);
    }

    // UPI Transfer method

    public void transfer(Bank receiver, int amount,
                         int enteredPin) {

        if (enteredPin != pin) {

            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");

        } else if (amount <= 0) {

            System.out.println("Invalid Amount");

        } else if (bankbalance < amount) {

            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");

        } else {

            bankbalance = bankbalance - amount;

            receiver.bankbalance =
                receiver.bankbalance + amount;

            System.out.println("UPI Transaction Successful");
            System.out.println();
            System.out.println("Sender: " + name);
            System.out.println("Receiver: " + receiver.name);
            System.out.println("Transferred Amount: " + amount);
        }

        System.out.println("Sender Balance: " + bankbalance);
        System.out.println("Receiver Balance: " +
                           receiver.bankbalance);
    }

    // Debit Card Payment method

    public void debitCardPayment(int amount) {

        if (amount <= 0) {

            System.out.println("Invalid Amount");

        } else if (bankbalance >= amount) {

            bankbalance = bankbalance - amount;

            System.out.println("Debit Card Payment Successful");
            System.out.println("Paid Amount: " + amount);
            System.out.println("Remaining Balance: " +
                               bankbalance);

        } else {

            System.out.println("Debit Card Payment Failed");
            System.out.println("Insufficient Balance");
        }
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        Bank b1 = new Bank("Bhuvana", 10, 1000, 1234);

        Bank b2 = new Bank("Devi", 11, 500, 1243);

        // Display account details

        System.out.println("Initial Account Details");

        b1.display();
        b2.display();

        System.out.println();

        // UPI Transaction

        b1.transfer(b2, 500, 1234);

        System.out.println();

        // Debit Card Payment

        b1.debitCardPayment(200);

        System.out.println();

        // Updated account details

        System.out.println("Final Account Details");

        b1.display();
        b2.display();
    }
}
