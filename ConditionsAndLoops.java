public class ConditionsAndLoops {
    public static void main(String[] args) {
        int attandance = 80;

        if (attandance >= 75) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");

            for (int i = 1; i <= 5; i++) {
                System.out.println("Iteration" + i);

                int attempts = 0;
                while (attempts < 3) {
                    System.out.println("Attempts" + (attempts + 1));
                    attempts++;
                }
            }
        }
    }
}
