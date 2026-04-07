/**
 * Abstract class representing a generic Room.
 * It defines common properties and behavior for all room types.
 *
 * @author YourName
 * @version 1.0
 */
abstract class Room {

    // Encapsulated attributes
    private int numberOfBeds;
    private double size; // in square meters
    private double pricePerNight;

    /**
     * Constructor to initialize common room properties
     */
    public Room(int numberOfBeds, double size, double pricePerNight) {
        this.numberOfBeds = numberOfBeds;
        this.size = size;
        this.pricePerNight = pricePerNight;
    }

    // Getters (Encapsulation)
    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public double getSize() {
        return size;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    /**
     * Abstract method to get room type
     */
    public abstract String getRoomType();

    /**
     * Common method to display room details
     */
    public void displayRoomDetails() {
        System.out.println("Room Type: " + getRoomType());
        System.out.println("Beds: " + numberOfBeds);
        System.out.println("Size: " + size + " sqm");
        System.out.println("Price per Night: $" + pricePerNight);
    }
}

/**
 * Single Room implementation
 */
class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 20.0, 50.0);
    }

    @Override
    public String getRoomType() {
        return "Single Room";
    }
}

/**
 * Double Room implementation
 */
class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 35.0, 90.0);
    }

    @Override
    public String getRoomType() {
        return "Double Room";
    }
}

/**
 * Suite Room implementation
 */
class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 60.0, 180.0);
    }

    @Override
    public String getRoomType() {
        return "Suite Room";
    }
}

/**
 * Main application class demonstrating room types and static availability.
 */
public class UC2 {

    /**
     * Entry point of the application
     */
    public static void main(String[] args) {

        System.out.println("Welcome to the Hotel Booking System");
        System.out.println("====================================");

        // Creating room objects (Polymorphism)
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Static availability (simple variables)
        int singleRoomAvailable = 5;
        int doubleRoomAvailable = 3;
        int suiteRoomAvailable = 2;

        // Display details
        System.out.println("\n--- Room Details ---\n");

        singleRoom.displayRoomDetails();
        System.out.println("Available: " + singleRoomAvailable);
        System.out.println();

        doubleRoom.displayRoomDetails();
        System.out.println("Available: " + doubleRoomAvailable);
        System.out.println();

        suiteRoom.displayRoomDetails();
        System.out.println("Available: " + suiteRoomAvailable);
        System.out.println();

        System.out.println("Application terminated successfully.");
    }
}