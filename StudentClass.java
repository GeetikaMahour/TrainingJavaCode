//create a student class with name , rollnumber and branch field.create two objects assign values and display each students details
class StudentClass {
    String name;
    int rollNumber;
    String branch;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println("--------------------------------------------------------------------------------------------------------------");
    }

    public static void main(String[] args) {

        StudentClass s1 = new StudentClass();
        s1.name = "Geetika";
        s1.rollNumber = 39;
        s1.branch = "Data Science";

        StudentClass s2 = new StudentClass();
        s2.name = "Deepa";
        s2.rollNumber = 76;
        s2.branch = "Information Technology";

        StudentClass s3 = new StudentClass();
        s3.name = "Harshika";
        s3.rollNumber = 15;
        s3.branch = "cybersecurity";

        s1.display();
        s2.display();
        s3.display();
    }
}