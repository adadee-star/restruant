public class singletable {
    private int tableNumber;
    private int capacity;
    private boolean isOccupied;
    private int currentGuests;
    private String reservationName;

    // Constructor
    public singletable(int tableNumber, int capacity) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.isOccupied = false;
        this.currentGuests = 0;
        this.reservationName = "";
    }

    // Getter for table number
    public int getTableNumber() {
        return tableNumber;
    }

    // Getter for capacity
    public int getCapacity() {
        return capacity;
    }

    // Check if table is occupied
    public boolean isOccupied() {
        return isOccupied;
    }

    // Getter for current number of guests
    public int getCurrentGuests() {
        return currentGuests;
    }

    // Getter for reservation name
    public String getReservationName() {
        return reservationName;
    }

    // Occupy the table
    public boolean occupyTable(int numberOfGuests, String customerName) {
        if (isOccupied) {
            System.out.println("Table " + tableNumber + " is already occupied.");
            return false;
        }

        if (numberOfGuests > capacity) {
            System.out.println("Number of guests exceeds table capacity.");
            return false;
        }

        if (numberOfGuests <= 0) {
            System.out.println("Number of guests must be greater than zero.");
            return false;
        }

        this.isOccupied = true;
        this.currentGuests = numberOfGuests;
        this.reservationName = customerName;
        System.out.println("Table " + tableNumber + " occupied by " + customerName +
                " with " + numberOfGuests + " guests.");
        return true;
    }

    // Release/clear the table
    public boolean releaseTable() {
        if (!isOccupied) {
            System.out.println("Table " + tableNumber + " is already empty.");
            return false;
        }

        System.out.println("Table " + tableNumber + " has been cleared.");
        this.isOccupied = false;
        this.currentGuests = 0;
        this.reservationName = "";
        return true;
    }

    // Check availability
    public boolean isAvailable() {
        return !isOccupied;
    }

    // Display table status
    public void displayStatus() {
        System.out.println("=== Table " + tableNumber + " ===");
        System.out.println("Capacity: " + capacity + " guests");
        System.out.println("Status: " + (isOccupied ? "OCCUPIED" : "AVAILABLE"));

        if (isOccupied) {
            System.out.println("Current Guests: " + currentGuests);
            System.out.println("Reserved by: " + reservationName);
        }
        System.out.println();
    }

    // toString method for easy printing
    @Override
    public String toString() {
        return "Table " + tableNumber + " | Capacity: " + capacity +
                " | Status: " + (isOccupied ? "OCCUPIED" : "AVAILABLE");
    }

    // Main method
    public static void main(String[] args) {
        singletable table1 = new singletable(1, 4);
        singletable table2 = new singletable(2, 6);

        table1.displayStatus();
        table2.displayStatus();

        table1.occupyTable(3, "Smith");
        table1.displayStatus();

        table2.occupyTable(5, "Johnson");
        table2.displayStatus();

        table1.releaseTable();
        table1.displayStatus();
    }
}
