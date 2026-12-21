import java.util.*;

interface SaverMode {
    default double savedUnits(double units) {
        return units * 0.75;
    }
}

abstract class Appliance {
    abstract double power();

    double calculateUnits(double hours) {
        return power() * hours / 1000;
    }

    double calculateCost(double units) {
        return units * 8;
    }
}

class Fridge extends Appliance {
    double power() {
        return 150;
    }
}

class AC extends Appliance implements SaverMode {
    double power() {
        return 1500;
    }
}

class TV extends Appliance {
    double power() {
        return 100;
    }
}

class Washer extends Appliance implements SaverMode {
    double power() {
        return 500;
    }
}

public class HomeApplianceEnergyReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        double total = 0;

        for (int i = 0; i < n; i++) {
            String[] input = sc.nextLine().trim().split("\\s+");

            String type = input[0];
            double hours = Double.parseDouble(input[1]);
            boolean saver = input.length > 2 &&
                            input[2].equals("SAVER");

            Appliance appliance;

            if (type.equals("FRIDGE"))
                appliance = new Fridge();
            else if (type.equals("AC"))
                appliance = new AC();
            else if (type.equals("TV"))
                appliance = new TV();
            else
                appliance = new Washer();

            double units = appliance.calculateUnits(hours);

            if (saver) {
                if (appliance instanceof SaverMode) {
                    units = ((SaverMode) appliance).savedUnits(units);
                } else {
                    System.out.println(
                        type + ": saver mode not supported"
                    );
                    continue;
                }
            }

            double cost = appliance.calculateCost(units);
            total += cost;

            System.out.printf(
                "%s: Units=%.2f Cost=%.2f%n",
                type, units, cost
            );
        }

        System.out.printf("Total Cost: %.2f%n", total);
        sc.close();
    }
}
