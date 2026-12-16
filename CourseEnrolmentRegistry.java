import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

// Named EnrolledStudent to avoid conflicts with any existing Student.class in your folder
class EnrolledStudent {
    private String studentId;
    private String name;
    private String email;
    private String course;

    public EnrolledStudent(String studentId, String name, String email, String course) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    @Override
    public String toString() {
        return String.format("ID: %-10s | Name: %-18s | Email: %-24s | Course: %s",
                studentId, name, email, course);
    }
}

public class CourseEnrolmentRegistry {

    // Required Java Collections
    private static List<EnrolledStudent> studentList = new ArrayList<>();
    private static Set<String> registeredEmails = new HashSet<>();
    private static Map<String, EnrolledStudent> studentByIdMap = new HashMap<>();

    public static void displayMenu() {
        System.out.println("\n==================================================");
        System.out.println("       COURSE ENROLMENT REGISTRY MENU");
        System.out.println("==================================================");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Search by ID");
        System.out.println("4. Show Total Student Count");
        System.out.println("5. Show Course-Wise Count (Stretch)");
        System.out.println("6. Exit");
        System.out.println("==================================================");
        System.out.print("Enter your choice (1-6): ");
    }

    public static void addStudent(Scanner scanner) {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: Student ID cannot be blank.");
            return;
        }

        // Check for duplicate Student ID using HashMap
        String normalizedId = id.toUpperCase();
        if (studentByIdMap.containsKey(normalizedId)) {
            System.out.println("Error: A student with ID '" + id + "' is already registered.");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Student name cannot be blank.");
            return;
        }

        System.out.print("Enter Student Email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Error: Email cannot be blank.");
            return;
        }

        // Check for duplicate Email using HashSet (case-insensitive)
        String normalizedEmail = email.toLowerCase();
        if (registeredEmails.contains(normalizedEmail)) {
            System.out.println("Error: The email '" + email + "' is already registered.");
            return;
        }

        System.out.print("Enter Course Name: ");
        String course = scanner.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("Error: Course name cannot be blank.");
            return;
        }

        EnrolledStudent newStudent = new EnrolledStudent(id, name, email, course);

        // Save to all three collections
        studentList.add(newStudent);
        registeredEmails.add(normalizedEmail);
        studentByIdMap.put(normalizedId, newStudent);

        System.out.println("Success: Registered " + name + " for " + course + ".");
    }

    public static void listAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students enrolled yet.");
            return;
        }

        System.out.println("\n--- Enrolled Students (In Registration Order) ---");
        for (int i = 0; i < studentList.size(); i++) {
            System.out.println((i + 1) + ". " + studentList.get(i));
        }
    }

    public static void searchById(Scanner scanner) {
        if (studentByIdMap.isEmpty()) {
            System.out.println("No students enrolled yet.");
            return;
        }

        System.out.print("Enter Student ID to search: ");
        String searchId = scanner.nextLine().trim().toUpperCase();

        EnrolledStudent found = studentByIdMap.get(searchId);
        if (found != null) {
            System.out.println("Student Found -> " + found);
        } else {
            System.out.println("No student found with ID '" + searchId + "'.");
        }
    }

    // Stretch Goal: Count how many students are enrolled in each course
    public static void showCourseWiseCount() {
        if (studentList.isEmpty()) {
            System.out.println("No students enrolled yet.");
            return;
        }

        Map<String, Integer> courseCounts = new HashMap<>();
        for (EnrolledStudent student : studentList) {
            String courseName = student.getCourse();
            courseCounts.put(courseName, courseCounts.getOrDefault(courseName, 0) + 1);
        }

        System.out.println("\n--- Course-Wise Student Count ---");
        for (Map.Entry<String, Integer> entry : courseCounts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " student(s)");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            displayMenu();

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number from 1 to 6.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear leftover newline

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    listAllStudents();
                    break;
                case 3:
                    searchById(scanner);
                    break;
                case 4:
                    System.out.println("Total Enrolled Students: " + studentList.size());
                    break;
                case 5:
                    showCourseWiseCount();
                    break;
                case 6:
                    System.out.println("Exiting Course Enrolment Registry. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please select between 1 and 6.");
            }
        }

        scanner.close();
    }
}