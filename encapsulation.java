import java.util.Scanner;

public class encapsulation {
    private int age;

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isEligibleToVote() {
        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        encapsulation user = new encapsulation();

        System.out.print("Enter your age: ");
        user.setAge(scanner.nextInt());

        if (user.isEligibleToVote()) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }

        scanner.close();
    }
}
