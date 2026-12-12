//Create a person class with name and age.Extend it with Student and add rollNumber and branch.Use a constructor and display methods.
public class PersonAndStudentInheritance {
    String name;
    int age;

    PersonAndStudentInheritance(String name,int age){
        this.name = name;
        this.age = age;

    }

    void display(){
        System.out.println("Name:" +name);
        System.out.println("Age:" +age);
    }
    public static void main(String[] args) {
        
    }
    
}
class Student extends PersonAndStudentInheritance{
    int rollNumber;
    String branch;

    Student(String name,int age,int rollNumber,String branch){
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    void displayStudent(){
        display();
        System.out.println("Roll Number:" +rollNumber);
        System.out.println("Branch:" +branch);
    }
}

