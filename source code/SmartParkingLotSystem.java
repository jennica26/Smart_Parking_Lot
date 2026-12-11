import java.util.ArrayList;
import java.util.Scanner;

class ParkingSlot {
    int slotNumber;
    String size;
    boolean occupied;

    ParkingSlot(int slotNumber, String size) {
        this.slotNumber = slotNumber;
        this.size = size;
        this.occupied = false;
    }
}

class Vehicle {
    String plateNumber;
    String size;

    Vehicle(String plateNumber, String size) {
        this.plateNumber = plateNumber;
        this.size = size;
    }
}

public class SmartParkingLotSystem {

    static ArrayList<ParkingSlot> slots = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void initializeSlots() {
        slots.add(new ParkingSlot(1, "Small"));
        slots.add(new ParkingSlot(2, "Small"));
        slots.add(new ParkingSlot(3, "Medium"));
        slots.add(new ParkingSlot(4, "Medium"));
        slots.add(new ParkingSlot(5, "Large"));
    }

    public static void displaySlots() {

        System.out.println("\n===== PARKING SLOT STATUS =====");

        for (ParkingSlot slot : slots) {
            System.out.println(
                    "Slot " + slot.slotNumber +
                    " | Size: " + slot.size +
                    " | Status: " +
                    (slot.occupied ? "Occupied" : "Available"));
        }
    }

    public static void assignParking() {

        System.out.print("Enter Plate Number: ");
        String plate = sc.nextLine();

        System.out.print("Enter Vehicle Size (Small/Medium/Large): ");
        String vehicleSize = sc.nextLine();

        Vehicle vehicle = new Vehicle(plate, vehicleSize);

        for (ParkingSlot slot : slots) {

            if (!slot.occupied &&
                    slot.size.equalsIgnoreCase(vehicle.size)) {

                slot.occupied = true;

                System.out.println("\n===== PARKING ASSIGNED =====");
                System.out.println("Vehicle: " + vehicle.plateNumber);
                System.out.println("Assigned Slot: " + slot.slotNumber);

                return;
            }
        }

        System.out.println("No available slot for this vehicle size.");
    }

    public static void releaseParking() {

        System.out.print("Enter Slot Number to Vacate: ");
        int slotNum = sc.nextInt();
        sc.nextLine();

        for (ParkingSlot slot : slots) {

            if (slot.slotNumber == slotNum) {

                if (slot.occupied) {
                    slot.occupied = false;
                    System.out.println("Slot released successfully.");
                } else {
                    System.out.println("Slot is already available.");
                }

                return;
            }
        }

        System.out.println("Slot not found.");
    }

    public static void calculateFee() {

        System.out.print("Enter Hours Parked: ");
        int hours = sc.nextInt();

        double fee = 40;

        if (hours > 1) {
            fee += (hours - 1) * 20;
        }

        System.out.print("Apply Student Discount? (Y/N): ");
        char discount = sc.next().charAt(0);

        if (discount == 'Y' || discount == 'y') {
            fee *= 0.80;
        }

        System.out.println("\n===== PAYMENT METHODS =====");
        System.out.println("1. Cash");
        System.out.println("2. GCash");
        System.out.println("3. PayMaya");
        System.out.println("4. Card");
        System.out.print("Select Payment Method: ");

        int paymentChoice = sc.nextInt();
        sc.nextLine();

        String paymentMethod = "";

        switch (paymentChoice) {

            case 1:
                paymentMethod = "Cash";

                System.out.print("Enter Amount Received: ₱");
                double cash = sc.nextDouble();

                if (cash >= fee) {

                    double change = cash - fee;

                    System.out.println("\n===== RECEIPT =====");
                    System.out.println("Fee: ₱" + fee);
                    System.out.println("Payment Method: Cash");
                    System.out.println("Cash Received: ₱" + cash);
                    System.out.println("Change: ₱" + change);
                    System.out.println("Payment Successful!");

                } else {
                    System.out.println("Insufficient Cash!");
                }
                break;

            case 2:
                paymentMethod = "GCash";

                System.out.print("Enter GCash Number: ");
                String gcash = sc.nextLine();

                System.out.println("\n===== RECEIPT =====");
                System.out.println("Fee: ₱" + fee);
                System.out.println("Payment Method: " + paymentMethod);
                System.out.println("GCash Number: " + gcash);
                System.out.println("Payment Successful!");
                break;

            case 3:
                paymentMethod = "PayMaya";

                System.out.print("Enter PayMaya Number: ");
                String paymaya = sc.nextLine();

                System.out.println("\n===== RECEIPT =====");
                System.out.println("Fee: ₱" + fee);
                System.out.println("Payment Method: " + paymentMethod);
                System.out.println("PayMaya Number: " + paymaya);
                System.out.println("Payment Successful!");
                break;

            case 4:
                paymentMethod = "Card";

                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();

                System.out.print("Enter Card Holder Name: ");
                String holderName = sc.nextLine();

                System.out.println("\n===== RECEIPT =====");
                System.out.println("Fee: ₱" + fee);
                System.out.println("Payment Method: " + paymentMethod);
                System.out.println("Card Holder: " + holderName);
                System.out.println("Card Number: " + cardNumber);
                System.out.println("Payment Successful!");
                break;

            default:
                System.out.println("Invalid Payment Method.");
        }
    }

    public static void monitorCapacity() {

        int occupied = 0;

        for (ParkingSlot slot : slots) {
            if (slot.occupied) {
                occupied++;
            }
        }

        System.out.println("\n===== PARKING CAPACITY =====");
        System.out.println("Occupied Slots: " + occupied);
        System.out.println("Available Slots: " + (slots.size() - occupied));
        System.out.println("Total Slots: " + slots.size());
    }

    public static void generateReport() {

        System.out.println("\n===== PARKING REPORT =====");

        monitorCapacity();
        displaySlots();
    }

    public static void customerMenu() {

        int choice;

        do {

            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. View Parking Slots");
            System.out.println("2. Park Vehicle");
            System.out.println("3. Calculate Parking Fee");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displaySlots();
                    break;

                case 2:
                    assignParking();
                    break;

                case 3:
                    calculateFee();
                    break;

                case 4:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 4);
    }

    public static void staffMenu() {

        int choice;

        do {

            System.out.println("\n===== STAFF MENU =====");
            System.out.println("1. View Parking Slots");
            System.out.println("2. Release Parking Slot");
            System.out.println("3. Monitor Capacity");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displaySlots();
                    break;

                case 2:
                    releaseParking();
                    break;

                case 3:
                    monitorCapacity();
                    break;

                case 4:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 4);
    }

    public static void adminMenu() {

        int choice;

        do {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View Parking Slots");
            System.out.println("2. Release Parking Slot");
            System.out.println("3. Monitor Capacity");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displaySlots();
                    break;

                case 2:
                    releaseParking();
                    break;

                case 3:
                    monitorCapacity();
                    break;

                case 4:
                    generateReport();
                    break;

                case 5:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);
    }

    public static void main(String[] args) {

        initializeSlots();

        System.out.println("=================================");
        System.out.println(" SMART PARKING LOT SYSTEM ");
        System.out.println("=================================");

        System.out.println("Select User Type:");
        System.out.println("1. Customer");
        System.out.println("2. Staff");
        System.out.println("3. Administrator");
        System.out.print("Enter Choice: ");

        int role = sc.nextInt();
        sc.nextLine();

        switch (role) {

            case 1:
                customerMenu();
                break;

            case 2:
                staffMenu();
                break;

            case 3:
                adminMenu();
                break;

            default:
                System.out.println("Invalid User Type.");
        }
    }
}