import java.util.*;

interface Insurable {
    double getDeclaredValue();

    default double insurance() {
        return getDeclaredValue() * 0.02;
    }
}

abstract class Parcel {
    protected double weight;
    protected double value;

    Parcel(double weight, double value) {
        this.weight = weight;
        this.value = value;
    }

    public double getDeclaredValue() {
        return value;
    }

    double standardCharge() {
        return 40 + 10 * weight;
    }

    abstract double charge();
}

class Standard extends Parcel {
    Standard(double weight, double value) {
        super(weight, value);
    }

    double charge() {
        return standardCharge();
    }
}

class Express extends Parcel implements Insurable {
    Express(double weight, double value) {
        super(weight, value);
    }

    double charge() {
        return 80 + 15 * weight;
    }
}

class Fragile extends Parcel implements Insurable {
    Fragile(double weight, double value) {
        super(weight, value);
    }

    double charge() {
        return standardCharge() + 50;
    }
}

public class ParcelShippingDesk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double grandTotal = 0;

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            double weight = sc.nextDouble();
            double value = sc.nextDouble();

            Parcel parcel;

            if (type.equals("STANDARD"))
                parcel = new Standard(weight, value);
            else if (type.equals("EXPRESS"))
                parcel = new Express(weight, value);
            else
                parcel = new Fragile(weight, value);

            double charge = parcel.charge();
            double insurance = 0;

            if (parcel instanceof Insurable)
                insurance = ((Insurable) parcel).insurance();

            double total = charge + insurance;
            grandTotal += total;

            System.out.printf(
                "%s: Charge=%.2f Insurance=%.2f Total=%.2f%n",
                type, charge, insurance, total
            );
        }

        System.out.printf("Grand Total: %.2f%n", grandTotal);
        sc.close();
    }
}
