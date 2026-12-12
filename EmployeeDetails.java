//create an employee class with two 
class EmployeeDetails {
    String name;
    int salary;

    void displaydetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("");
    }

    public static void main(String[] args) {

        //first object
        EmployeeDetails e1 = new EmployeeDetails();
        e1.name = "Geetika";
        e1.salary = 100000;

        //second object
        EmployeeDetails e2 = new EmployeeDetails();
        e2.name = "Priya";
        e2.salary = 45000;

        // Displaying employee details
        e1.displaydetails();
        e2.displaydetails();
    }
}