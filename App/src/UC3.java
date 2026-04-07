import java.util.HashMap;
import java.util.Map;

class RoomInventory {

    // Centralized storage for room availability
    private Map<String, Integer> inventory;

    // Constructor: Initialize inventory with room types and counts
    public RoomInventory() {
        inventory = new HashMap<>();
    }

    // Register a room type with initial availability
    public void addRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    // Get availability of a specific room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability (e.g., booking or cancellation)
    public void updateAvailability(String roomType, int change) {
        int current = inventory.getOrDefault(roomType, 0);
        int updated = current + change;

        if (updated < 0) {
            System.out.println("Error: Not enough rooms available for " + roomType);
        } else {
            inventory.put(roomType, updated);
        }
    }

    // Display full inventory
    public void displayInventory() {
        System.out.println("Current Room Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

// Demo / Driver class
public class UC3 {

    public static void main(String[] args) {

        // Step 1: Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Step 2: Register room types
        inventory.addRoomType("Single", 10);
        inventory.addRoomType("Double", 5);
        inventory.addRoomType("Suite", 2);

        // Step 3: Display initial state
        inventory.displayInventory();

        // Step 4: Simulate booking (reduce availability)
        inventory.updateAvailability("Single", -2);
        inventory.updateAvailability("Suite", -1);

        // Step 5: Simulate cancellation (increase availability)
        inventory.updateAvailability("Double", 1);

        // Step 6: Retrieve specific availability
        System.out.println("\nAvailable Single Rooms: " +
                inventory.getAvailability("Single"));

        // Step 7: Display updated state
        inventory.displayInventory();
    }
}