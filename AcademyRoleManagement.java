// Stretch Goal: Interface for payment calculation
interface Payable {
    double calculatePayment();
}

// Base Class: Person
class Person {
    private String name;
    private String email;
    private String phone;

    public Person(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Name cannot be blank.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Email cannot be blank.");
        }
        this.name = name.trim();
        this.email = email.trim();
        this.phone = (phone == null || phone.trim().isEmpty()) ? "N/A" : phone.trim();
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Base method to be overridden by child classes
    public void displayDetails() {
        System.out.println("Name  : " + name);
        System.out.println("Email : " + email);
        System.out.println("Phone : " + phone);
    }

    // Stretch Goal: Formatted profile summary
    public String getFormattedProfileSummary() {
        return String.format("%s (%s | %s)", name, email, phone);
    }
}

// Child Class 1: Student
class Student extends Person {
    private String studentId;
    private String enrolledCourse;

    public Student(String name, String email, String phone, String studentId, String enrolledCourse) {
        super(name, email, phone);
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Student ID cannot be blank.");
        }
        if (enrolledCourse == null || enrolledCourse.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Enrolled course cannot be blank.");
        }
        this.studentId = studentId.trim();
        this.enrolledCourse = enrolledCourse.trim();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getEnrolledCourse() {
        return enrolledCourse;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Student Details ---");
        System.out.println("Student ID      : " + studentId);
        super.displayDetails();
        System.out.println("Enrolled Course : " + enrolledCourse);
        System.out.println("Profile Summary : " + getFormattedProfileSummary());
        System.out.println("-----------------------");
    }

    @Override
    public String getFormattedProfileSummary() {
        return String.format("[Student %s] %s - Course: %s", studentId, super.getFormattedProfileSummary(), enrolledCourse);
    }
}

// Child Class 2: Trainer (implements Stretch Goal Payable)
class Trainer extends Person implements Payable {
    private String trainerId;
    private String specialization;
    private double hourlyRate;
    private int hoursWorked;

    public Trainer(String name, String email, String phone, String trainerId, String specialization, double hourlyRate, int hoursWorked) {
        super(name, email, phone);
        if (trainerId == null || trainerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Trainer ID cannot be blank.");
        }
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Specialization cannot be blank.");
        }
        this.trainerId = trainerId.trim();
        this.specialization = specialization.trim();
        this.hourlyRate = Math.max(0, hourlyRate);
        this.hoursWorked = Math.max(0, hoursWorked);
    }

    public String getTrainerId() {
        return trainerId;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public double calculatePayment() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Trainer Details ---");
        System.out.println("Trainer ID      : " + trainerId);
        super.displayDetails();
        System.out.println("Specialization  : " + specialization);
        System.out.printf("Calculated Pay  : $%.2f (%d hrs @ $%.2f/hr)\n", calculatePayment(), hoursWorked, hourlyRate);
        System.out.println("Profile Summary : " + getFormattedProfileSummary());
        System.out.println("-----------------------");
    }

    @Override
    public String getFormattedProfileSummary() {
        return String.format("[Trainer %s] %s - Specialty: %s", trainerId, super.getFormattedProfileSummary(), specialization);
    }
}

// Main Execution Class
public class AcademyRoleManagement {
    public static void main(String[] args) {
        System.out.println("=== Testing Validation for Invalid Data ===");
        try {
            // Attempting to create a student with a blank email
            Student invalidStudent = new Student("John Doe", "   ", "9876543210", "S100", "Java");
            invalidStudent.displayDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Error -> " + e.getMessage());
        }

        try {
            // Attempting to create a trainer with a blank name
            Trainer invalidTrainer = new Trainer("", "trainer@academy.com", "9123456780", "T200", "Spring Boot", 50.0, 20);
            invalidTrainer.displayDetails();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Error -> " + e.getMessage());
        }

        System.out.println("\n=== Creating Valid Academy Records ===");
        // Create at least two students
        Student s1 = new Student("Aarav Sharma", "aarav.sharma@academy.com", "9820011223", "STU-001", "Full Stack Java");
        Student s2 = new Student("Priya Nair", "priya.nair@academy.com", "9820044556", "STU-002", "Cloud & DevOps");

        // Create at least two trainers
        Trainer t1 = new Trainer("Vikram Deshmukh", "vikram.d@academy.com", "9930077889", "TRN-101", "Core Java & Microservices", 65.0, 40);
        Trainer t2 = new Trainer("Sneha Kulkarni", "sneha.k@academy.com", "9930099001", "TRN-102", "Database & SQL Tuning", 60.0, 32);

        // Polymorphic array holding both Students and Trainers
        Person[] academyMembers = { s1, s2, t1, t2 };

        for (Person member : academyMembers) {
            member.displayDetails();
        }
    }
}