import java.util.Scanner;

class Student {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        int rollNo;

        // Validate roll number
        while (true) {
            System.out.print("Enter Roll Number: ");
            rollNo = sc.nextInt();

            if (rollNo > 0) {
                break;
            }

            System.out.println("Invalid! Roll number must be positive.");
        }

        float marks;

        // Validate marks
        while (true) {
            System.out.print("Enter Marks (0-100): ");
            marks = sc.nextFloat();

            if (marks >= 0 && marks <= 100) {
                break;
            }

            System.out.println("Invalid! Marks must be between 0 and 100.");
        }

        // Display student details
        System.out.println("\n--- Student Details ---");
        System.out.println("Full Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);

        sc.close();
    }
}