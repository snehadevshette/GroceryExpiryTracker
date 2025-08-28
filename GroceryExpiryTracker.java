package groceryexpirytracker;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class GroceryExpiryTracker {

    public static void main(String[] args) {
        ArrayList<GroceryItem> itemList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Grocery Expiry Tracker ---");
            System.out.println("1. Add Item");
            System.out.println("2. View All Items");
            System.out.println("3. View Expired Items");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter expiry date (YYYY-MM-DD): ");
                    String dateInput = sc.nextLine();
                    LocalDate date = LocalDate.parse(dateInput);
                    itemList.add(new GroceryItem(name, date));
                    System.out.println("Item added!");
                    break;

                case 2:
                    System.out.println("All Items:");
                    for (GroceryItem item : itemList) {
                        System.out.println(item);
                    }
                    break;

                case 3:
                    System.out.println("Expired Items:");
                    LocalDate today = LocalDate.now();
                    for (GroceryItem item : itemList) {
                        if (item.getExpiryDate().isBefore(today)) {
                            System.out.println(item);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
