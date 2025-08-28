package groceryexpirytracker;

import java.time.LocalDate;

public class GroceryItem {
    String name;
    LocalDate expiryDate;

    public GroceryItem(String name, LocalDate expiryDate) {
        this.name = name;
        this.expiryDate = expiryDate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    @Override
    public String toString() {
        return name + " (Expires on: " + expiryDate + ")";
    }
}
