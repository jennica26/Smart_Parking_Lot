import java.util.ArrayList;
import java.util.Scanner;


public class SmartParkingLot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SmartParkingApp app = new SmartParkingApp();
        int choice;

        do {
            System.out.println("\n===== SMART PARKING LOT =====");
            System.out.println("[1] Start Parking");
            System.out.println("[2] Staff View");
            System.out.println("[3] Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = input.nextLine();
                    System.out.print("Enter Plate Number: ");
                    String plate = input.nextLine();
                    System.out.println(app.startParking(name, plate));
                    break;

                case 2:
                    int staffChoice;
                    do {
                        System.out.println("\n===== STAFF MENU =====");
                        System.out.println("[1] View Parking Status");
                        System.out.println("[2] Check-in Reservation");
                        System.out.println("[3] Back to Main Menu");
                        System.out.print("Enter choice: ");
                        staffChoice = input.nextInt();

                        switch (staffChoice) {
                            case 1:
                                System.out.println(app.getStaffView());
                                break;
                            case 2:
                                System.out.print("Enter Reservation ID: ");
                                int id = input.nextInt();
                                System.out.println(app.checkInReservation(id));
                                break;
                            case 3:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (staffChoice != 3);
                    break;

                case 3:
                    System.out.println(app.exitMessage());
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 3);
        input.close();
    }
}


class SmartParkingApp {
    private ParkingLot parkingLot;
    private ArrayList<Reservation> reservations;
    private ArrayList<Reservation> waitingQueue;
    private int nextReservationId = 1;

    public SmartParkingApp() {
        parkingLot = new ParkingLot();
        reservations = new ArrayList<>();
        waitingQueue = new ArrayList<>();
    }

    // Customer Parking Process
    public String startParking(String name, String plate) {
        StringBuilder result = new StringBuilder();
        Vehicle vehicle = new Vehicle(plate);
        Customer customer = new Customer(name, vehicle);

        result.append("\n===== PARKING PROCESS =====\n");
        result.append(parkingLot.displayAvailableSlots());

        Reservation reservation = new Reservation(nextReservationId++, customer, vehicle);
        ParkingSlot slot = parkingLot.assignAvailableSlot();

        if (slot != null) {
            reservation.setParkingSlot(slot);
            reservation.setStatus("RESERVED");
            result.append("Customer: ").append(name).append("\n");
            result.append("Vehicle: ").append(plate).append("\n");
            result.append("Assigned Slot: ").append(slot.getSlotNumber()).append("\n");
            result.append("Reservation Status: RESERVED\n");

            Payment payment = new Payment(40.00);
            result.append(customer.makePayment(payment));
            Receipt receipt = new Receipt(payment);
            result.append(receipt.showReceipt());
        } else {
            reservation.setStatus("WAITING");
            waitingQueue.add(reservation);
            result.append("No available parking slots.\n");
            result.append("Customer added to waiting queue.\n");
        }

        reservations.add(reservation);
        result.append("Reservation ID: ").append(reservation.getReservationId()).append("\n");
        result.append("===== TRANSACTION COMPLETE =====\n");
        return result.toString();
    }

    // ✅ STAFF VIEW — Reads from the same classes
    public String getStaffView() {
        StringBuilder result = new StringBuilder();
        result.append("\n===== STAFF PARKING DASHBOARD =====\n");

        // Parking Slot Status
        result.append("\n--- PARKING SLOT STATUS ---\n");
        for (ParkingSlot slot : parkingLot.getSlots()) {
            result.append("Slot ").append(slot.getSlotNumber())
                  .append(" : ").append(slot.getStatus()).append("\n");
        }

        // Usage Summary
        result.append("\n--- PARKING USAGE SUMMARY ---\n");
        result.append("Total Slots: ").append(parkingLot.getTotalSlots()).append("\n");
        result.append("Available: ").append(parkingLot.countSlots("AVAILABLE")).append("\n");
        result.append("Reserved: ").append(parkingLot.countSlots("RESERVED")).append("\n");
        result.append("Occupied: ").append(parkingLot.countSlots("OCCUPIED")).append("\n");

        // Reservation Records
        result.append("\n--- RESERVATION RECORDS ---\n");
        if (reservations.isEmpty()) {
            result.append("No reservation records yet.\n");
        } else {
            for (Reservation r : reservations) {
                result.append("Reservation ID: ").append(r.getReservationId()).append("\n");
                result.append("Customer: ").append(r.getCustomer().getName()).append("\n");
                result.append("Vehicle: ").append(r.getVehicle().getPlate()).append("\n");
                result.append("Parking Slot: ").append(r.getSlotNumber()).append("\n");
                result.append("Status: ").append(r.getStatus()).append("\n");
                result.append("-------------------------\n");
            }
        }

        // Waiting Queue
        result.append("\n--- WAITING QUEUE ---\n");
        if (waitingQueue.isEmpty()) {
            result.append("No customers waiting.\n");
        } else {
            for (Reservation r : waitingQueue) {
                result.append("Reservation ID: ").append(r.getReservationId())
                      .append(" | Customer: ").append(r.getCustomer().getName()).append("\n");
            }
        }

        result.append("\n===== END OF STAFF VIEW =====\n");
        return result.toString();
    }

    // ✅ STATUS CHANGES go through App Class only
    public String checkInReservation(int reservationId) {
        for (Reservation r : reservations) {
            if (r.getReservationId() == reservationId) {
                if (!r.getStatus().equals("RESERVED")) {
                    return "Reservation cannot be checked in. Current status: " + r.getStatus();
                }
                ParkingSlot slot = r.getParkingSlot();
                if (slot == null) return "No parking slot assigned.";

                // App class controls all status changes
                parkingLot.occupySlot(slot);
                r.setStatus("CHECKED-IN");

                return "\nCheck-in successful!\n" +
                       "Reservation ID: " + reservationId + "\n" +
                       "Customer: " + r.getCustomer().getName() + "\n" +
                       "Parking Slot: " + slot.getSlotNumber() + "\n" +
                       "New Slot Status: OCCUPIED\n";
            }
        }
        return "Reservation ID not found.";
    }

    public String exitMessage() {
        return "Thank you for using Smart Parking Lot!";
    }
}


class ParkingLot {
    private ArrayList<ParkingSlot> slots;

    public ParkingLot() {
        slots = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            slots.add(new ParkingSlot(i));
        }
    }

    public ArrayList<ParkingSlot> getSlots() { return slots; }
    public int getTotalSlots() { return slots.size(); }

    public String displayAvailableSlots() {
        return "Available parking slots: " + countSlots("AVAILABLE") + "\n";
    }

    public ParkingSlot assignAvailableSlot() {
        for (ParkingSlot slot : slots) {
            if (slot.getStatus().equals("AVAILABLE")) {
                slot.setStatus("RESERVED");
                return slot;
            }
        }
        return null;
    }

    public void occupySlot(ParkingSlot slot) {
        if (slot != null && slot.getStatus().equals("RESERVED")) {
            slot.setStatus("OCCUPIED");
        }
    }

    public int countSlots(String status) {
        int count = 0;
        for (ParkingSlot s : slots) {
            if (s.getStatus().equals(status)) count++;
        }
        return count;
    }
}


class ParkingSlot {
    private int slotNumber;
    private String status;

    public ParkingSlot(int number) {
        slotNumber = number;
        status = "AVAILABLE";
    }

    public int getSlotNumber() { return slotNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}


class Vehicle {
    private String plateNumber;
    public Vehicle(String plate) { plateNumber = plate; }
    public String getPlate() { return plateNumber; }
}


class Customer {
    private String name;
    private Vehicle vehicle;
    public Customer(String name, Vehicle vehicle) {
        this.name = name;
        this.vehicle = vehicle;
    }
    public String getName() { return name; }
    public Vehicle getVehicle() { return vehicle; }
    public String makePayment(Payment payment) { return payment.processPayment(); }
}


class Reservation {
    private int reservationId;
    private Customer customer;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private String status;

    public Reservation(int id, Customer customer, Vehicle vehicle) {
        reservationId = id;
        this.customer = customer;
        this.vehicle = vehicle;
        parkingSlot = null;
        status = "PENDING";
    }

    public int getReservationId() { return reservationId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSlot getParkingSlot() { return parkingSlot; }
    public void setParkingSlot(ParkingSlot slot) { parkingSlot = slot; }

    public String getSlotNumber() {
        return parkingSlot == null ? "Not Assigned" : String.valueOf(parkingSlot.getSlotNumber());
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}


class Payment {
    private double amount;
    public Payment(double amount) { this.amount = amount; }
    public String processPayment() { return "Payment processed: ₱" + amount + "\n"; }
    public double getAmount() { return amount; }
}


class Receipt {
    private Payment payment;
    public Receipt(Payment payment) { this.payment = payment; }
    public String showReceipt() {
        return "[RECEIPT] Amount Paid: ₱" + payment.getAmount() + " — Thank You!\n";
    }
}
