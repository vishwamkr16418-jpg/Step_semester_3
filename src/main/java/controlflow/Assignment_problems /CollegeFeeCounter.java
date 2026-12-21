import java.util.*;

interface Transport {
    default double transportFee() {
        return 12000;
    }
}

abstract class Student {
    protected String name;
    protected static final double TUITION = 40000;

    Student(String name) {
        this.name = name;
    }

    abstract double fee();
}

class DayScholar extends Student implements Transport {
    DayScholar(String name) {
        super(name);
    }

    double fee() {
        return TUITION;
    }
}

class Hosteller extends Student {
    Hosteller(String name) {
        super(name);
    }

    double fee() {
        return TUITION + 60000;
    }
}

class Scholar extends Student implements Transport {
    Scholar(String name) {
        super(name);
    }

    double fee() {
        return TUITION / 2;
    }
}

public class CollegeFeeCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double total = 0;

        for (int i = 0; i < n; i++) {
            String type = sc.next();
            String name = sc.next();
            Student student;

            if (type.equals("DAY_SCHOLAR"))
                student = new DayScholar(name);
            else if (type.equals("HOSTELLER"))
                student = new Hosteller(name);
            else
                student = new Scholar(name);

            double fee = student.fee();

            if (student instanceof Transport)
                fee += ((Transport) student).transportFee();

            total += fee;

            System.out.printf("%s: %.2f%n", name, fee);
        }

        System.out.printf("Total Collected: %.2f%n", total);
        sc.close();
    }
}
