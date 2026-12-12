import java.util.Scanner;

public class WorkShopInvoice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            // Input participant details
            System.out.print("\nEnter Participant Name: ");
            String name = sc.nextLine();

            if (name.trim().isEmpty()) {
                System.out.println("Invalid Name!");
                continue;
            }

            System.out.print("Enter Number of Seats (1-20): ");
            int seats = sc.nextInt();

            if (seats < 1 || seats > 20) {
                System.out.println("Invalid Seat Count!");
                sc.nextLine();
                continue;
            }

            System.out.println("Ticket Category:");
            System.out.println("1. Student (Rs.1200)");
            System.out.println("2. Professional (Rs.2000)");
            System.out.print("Enter Category: ");
            int category = sc.nextInt();

            if (category != 1 && category != 2) {
                System.out.println("Invalid Category!");
                sc.nextLine();
                continue;
            }

            System.out.print("Early Bird Discount? (Y/N): ");
            char early = sc.next().charAt(0);

            if (early != 'Y' && early != 'y' &&
                early != 'N' && early != 'n') {
                System.out.println("Invalid Y/N Value!");
                sc.nextLine();
                continue;
            }

            // Calculate subtotal
            double price;

            if (category == 1) {
                price = 1200;
            } else {
                price = 2000;
            }

            double subtotal = seats * price;

            // Early bird discount
            double earlyDiscount = 0;

            if (early == 'Y' || early == 'y') {
                earlyDiscount = subtotal * 0.10;
            }

            // Amount after early bird discount
            double amount = subtotal - earlyDiscount;

            // Group discount
            double groupDiscount = 0;

            if (seats >= 5) {
                groupDiscount = amount * 0.05;
            }

            // Taxable amount
            double taxableAmount = amount - groupDiscount;

            // GST calculation
            double gst = taxableAmount * 0.18;

            // Final amount
            double finalAmount = taxableAmount + gst;

            // Print Invoice
            System.out.println("\n====== WORKSHOP INVOICE ======");

            System.out.println("Participant Name: " + name);

            if (category == 1) {
                System.out.println("Category: Student");
            } else {
                System.out.println("Category: Professional");
            }

            System.out.println("Seats: " + seats);

            System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
            System.out.printf("Early Bird Discount: Rs. %.2f%n", earlyDiscount);
            System.out.printf("Group Discount: Rs. %.2f%n", groupDiscount);
            System.out.printf("Taxable Amount: Rs. %.2f%n", taxableAmount);
            System.out.printf("GST (18%%): Rs. %.2f%n", gst);
            System.out.printf("Final Payable Amount: Rs. %.2f%n", finalAmount);

            System.out.println("==============================");

            // Continue or Exit
            System.out.print("\nDo you want another registration? (Y/N): ");
            char choice = sc.next().charAt(0);
            sc.nextLine();

            if (choice == 'N' || choice == 'n') {
                System.out.println("Thank You!");
                break;
            }
        }

        sc.close();
    }
}