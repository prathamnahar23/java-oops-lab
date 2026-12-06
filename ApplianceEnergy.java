class Appliance {
    String name;
    double power;
    double hours;

    Appliance(String name, double power, double hours) {
        this.name = name;
        this.power = power;
        this.hours = hours;
    }

    double energy() {
        return (power * hours) / 1000;
    }
}

class Fan extends Appliance {
    Fan(double p, double h) {
        super("Fan", p, h);
    }
}

class Light extends Appliance {
    Light(double p, double h) {
        super("Light", p, h);
    }
}

class AC extends Appliance {
    AC(double p, double h) {
        super("AC", p, h);
    }
}

public class ApplianceEnergy {
    public static void main(String[] args) {
        Appliance[] list = {
            new Fan(75, 8),
            new Light(12, 6),
            new AC(1500, 4)
        };
        for (Appliance a : list) {
            System.out.println(a.name + ": " + a.energy() + " kWh");
        }
    }
}
