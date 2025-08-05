import java.util.Scanner;

class EmployeeUtils {
    public static boolean validateID(String id) {
        return id.matches("\\d{5}");
    }
}

class TrainingModule {
    String title;
    int durationInHrs;

    TrainingModule(String title, int durationInHrs) {
        this.title = title;
        this.durationInHrs = durationInHrs;
    }

    void showModule() {
        System.out.println("Training Module: " + title + " | Duration: " + durationInHrs + " hrs");
    }
}

class Employee {
    int id;
    String name;
    String department;
    TrainingModule module;

    Employee() {
        this(0, "Default", "General");
    }

    Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void showDetails() {
        System.out.println("\nEmployee Info:");
        System.out.println("Name: " + name + " | ID: " + id + " | Department: " + department);
    }

    int calculateBonus(int base) {
        return base / 10;
    }

    int calculateBonus(int base, int rating) {
        return (base / 10) * rating / 5;
    }

    static Employee readEmployee(Scanner sc) {
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        String idStr = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        boolean isValid = EmployeeUtils.validateID(idStr);
        int id = isValid ? Integer.parseInt(idStr) : 0;

        Employee emp = new Employee(id, name, dept);
        emp.module = new TrainingModule("Java Basics", 10);

        // ✅ Print Valid ID first, then employee details
        System.out.println("\nValid ID: " + isValid);
        emp.showDetails();

        return emp;
    }
}

class StringAnalyzer {
    static void analyze(String sentence) {
        System.out.println("\nOriginal: " + sentence);

        StringBuilder sb = new StringBuilder(sentence);
        System.out.println("Reversed: " + sb.reverse());

        String s1 = "HDFC";
        String s2 = "hdfc";

        System.out.println("\nString Comparison: " + s1 + " equals " + s2 + " → " + s1.equals(s2));
        System.out.println("String Comparison: " + s1 + " compareTo " + s1 + " → " + s1.compareTo(s1));
    }
}

public class HDFCTrainingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp = Employee.readEmployee(sc);

        System.out.println();
        emp.module.showModule();

        int baseBonus = 5000;
        System.out.println();
        System.out.println("Bonus (base " + baseBonus + "): " + emp.calculateBonus(baseBonus));
        System.out.println("Bonus (base " + baseBonus + ", rating 5): " + emp.calculateBonus(baseBonus, 5));

        System.out.print("\nEnter a sentence: ");
        String sentence = sc.nextLine();
        StringAnalyzer.analyze(sentence);

        int[] scores = {78, 90, 67, 82, 85};
        int sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;

        for (int score : scores) {
            sum += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }

        double avg = (double) sum / scores.length;

        System.out.print("\nScores: ");
        for (int s : scores) System.out.print(s + " ");
        System.out.println("\nAverage: " + avg + " | Max: " + max + " | Min: " + min);

        System.out.println("\nMultiplication Table:");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print((i * j) + " ");
            }
            System.out.println();
        }

        if (args.length >= 3) {
            try {
                int a = Integer.parseInt(args[0]);
                int b = Integer.parseInt(args[1]);
                int c = Integer.parseInt(args[2]);
                int total = a + b + c;
                System.out.println("\nSum from args: " + total);
            } catch (Exception e) {
                System.out.println("\nInvalid command-line arguments.");
            }
        } else {
            System.out.println("\nProvide 3 integers as command-line arguments to see the sum.");
        }

        sc.close();
    }
}
