import java.util.Scanner;

public class TrainerSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Trainer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double salary = sc.nextDouble();

        if (salary <= 0) {
            System.out.println("Invalid Salary!");
            return;
        }

        System.out.print("Enter Working Days (1-31): ");
        int workingDays = sc.nextInt();

        if (workingDays < 1 || workingDays > 31) {
            System.out.println("Invalid Working Days!");
            return;
        }

        System.out.print("Enter Present Days: ");
        int presentDays = sc.nextInt();

        System.out.print("Enter Approved Paid Leave Days: ");
        int leaveDays = sc.nextInt();

        // Validate attendance
        if (presentDays < 0 || leaveDays < 0 ||
            (presentDays + leaveDays) > workingDays) {

            System.out.println("Invalid Attendance Details!");
            return;
        }

        // Calculate payable days
        int payableDays = presentDays + leaveDays;

        // Calculate daily rate
        double dailyRate = salary / workingDays;

        // Calculate attendance percentage
        double attendancePercentage =
                (payableDays * 100.0) / workingDays;

        // Calculate gross payable
        double grossPayable = dailyRate * payableDays;

        // Calculate attendance penalty
        double penalty = 0;

        if (payableDays < (workingDays * 0.75)) {
            penalty = salary * 0.02;
        }

        // Calculate final payable
        double finalPayable = grossPayable - penalty;

        if (finalPayable < 0) {
            finalPayable = 0;
        }

        // Display salary details
        System.out.println("\n===== TRAINER SALARY SLIP =====");

        System.out.println("Trainer Name: " + name);

        System.out.printf("Daily Rate: Rs. %.2f%n", dailyRate);

        System.out.println("Payable Days: " + payableDays);

        System.out.printf("Attendance Percentage: %.2f%%%n",
                attendancePercentage);

        System.out.printf("Gross Payable: Rs. %.2f%n",
                grossPayable);

        System.out.printf("Attendance Penalty: Rs. %.2f%n",
                penalty);

        System.out.printf("Final Payable: Rs. %.2f%n",
                finalPayable);

        System.out.println("===============================");

        sc.close();
    }
}