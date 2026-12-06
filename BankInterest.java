class Bank {
    double getRate() {
        return 0;
    }
}

class SBI extends Bank {
    @Override
    double getRate() {
        return 6.5;
    }
}

class Kotak extends Bank {
    @Override
    double getRate() {
        return 7.0;
    }
}

public class BankInterest {
    public static void main(String[] args) {
        Bank b1 = new SBI();
        Bank b2 = new Kotak();
        System.out.println("SBI Interest Rate: " + b1.getRate() + "%");
        System.out.println("Kotak Interest Rate: " + b2.getRate() + "%");
    }
}
