import java.util.*;

abstract class Ticket {
    private static final double FEE = 20;

    abstract double getPrice();

    double calculateAmount(int count) {
        return (getPrice() + FEE) * count;
    }
}

class Regular extends Ticket {
    double getPrice() {
        return 150;
    }
}

class Premium extends Ticket {
    double getPrice() {
        return 250;
    }
}

class Recliner extends Ticket {
    double getPrice() {
        return 400;
    }
}

public class MovieTicketCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double total = 0;

        for (int i = 0; i < n; i++) {
            String seat = sc.next();
            int count = sc.nextInt();
            Ticket ticket;

            if (seat.equals("REGULAR"))
                ticket = new Regular();
            else if (seat.equals("PREMIUM"))
                ticket = new Premium();
            else
                ticket = new Recliner();

            double amount = ticket.calculateAmount(count);
            total += amount;

            System.out.printf("%s: %.2f%n", seat, amount);
        }

        System.out.printf("Total: %.2f%n", total);
        sc.close();
    }
}
