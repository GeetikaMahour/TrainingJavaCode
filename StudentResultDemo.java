public class StudentResultDemo {
    String name;
    int rollnumber;
    int[] marks;

    StudentResultDemo(String name, int rollnumber, int[] marks) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.marks = marks;
    }

    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public static void main(String[] args) {
        StudentResultDemo student = new StudentResultDemo("Student", 1, new int[]{85, 90, 95});
        System.out.println(student.calculateTotal());
    }
}
