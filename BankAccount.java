class BankAccount {
    int accountNo;
    String holder;
    double balance;

    BankAccount(int accountNo, String holder, double balance) {
        this.accountNo = accountNo;
        this.holder = holder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void display() {
        System.out.println(accountNo + " | " + holder + " | Balance: Rs. " + balance);
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount(1042, "Pratham", 5000);
        a.deposit(1500);
        a.withdraw(2000);
        a.display();
    }
}
