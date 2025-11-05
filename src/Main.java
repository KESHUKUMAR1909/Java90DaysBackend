import entity.Customer;
import service.BillingService;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();

        while (true) {
            try {
                System.out.println("\n==== Billing System Menu ====");
                System.out.println("1. Add Customer");
                System.out.println("2. Generate Invoice");
                System.out.println("3. Show Invoices");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Customer Name: ");
                        String name = sc.next();
                        System.out.print("Enter Phone: ");
                        String phone = sc.next();
                        service.addCustomer(new Customer(0, name, phone));
                        System.out.println("✅ Customer added successfully!");
                        break;

                    case 2:
                        System.out.print("Enter Customer ID: ");
                        int cid = sc.nextInt();
                        System.out.print("Enter Vehicle ID: ");
                        int vid = sc.nextInt();
                        System.out.print("Enter Number of Services: ");
                        int n = sc.nextInt();

                        List<Integer> sids = new ArrayList<>();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter Service ID " + (i + 1) + ": ");
                            sids.add(sc.nextInt());
                        }

                        service.createInvoice(cid, vid, sids);
                        System.out.println("✅ Invoice created successfully!");
                        break;

                    case 3:
                        service.showAllInvoices();
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("⚠️ Not a valid choice, please try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println("❌ Invalid input! Please enter numeric values where required.");
                sc.nextLine(); // clear the invalid input
            } catch (Exception e) {
                System.out.println("⚠️ An unexpected error occurred: " + e.getMessage());
                // Optional: e.printStackTrace(); // for debugging
            }
        }
    }
}
