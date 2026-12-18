import java.util.Scanner;

public class SmartParkingLot {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        SmartParkingApp app = new SmartParkingApp();

        System.out.println("===== SMART PARKING LOT =====");
        System.out.println("[1] Start Parking");
        System.out.println("[2] Exit");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();

        // The menu only reads input, calls the app,
        // and prints the result.
        switch (choice) {

            case 1:
                System.out.println(app.startParking());
                break;

            case 2:
                System.out.println(app.exitMessage());
                break;

            default:
                System.out.println(app.invalidChoice());
                break;
        }

        input.close();
    }
}


// APPLICATION CLASS
// Handles the main parking process.
class SmartParkingApp {

    public String startParking() {

        StringBuilder result = new StringBuilder();

        ParkingLot parkingLot = new ParkingLot();
        Vehicle vehicle = new Vehicle("ILY-2468");
        Customer customer = new Customer("Taekook", vehicle);

        result.append("\n===== PARKING PROCESS =====\n");

        result.append(parkingLot.displayAvailableSlots());

        Reservation reservation = customer.createReservation();

        result.append(reservation.assignParkingSlot());

        Payment payment = new Payment(40.00);

        result.append(customer.makePayment(payment));

        Receipt receipt = new Receipt(payment);

        result.append(receipt.showReceipt());

        result.append("===== TRANSACTION COMPLETE =====\n");

        return result.toString();
    }

    public String exitMessage() {
        return "Thank you for using Smart Parking Lot!";
    }

    public String invalidChoice() {
        return "Invalid choice.";
    }
}


// PARKING LOT CLASS
class ParkingLot {

    public String displayAvailableSlots() {
        return "Available parking slots: 12\n";
    }
}


// VEHICLE CLASS
class Vehicle {

    private String plateNumber;

    public Vehicle(String plate) {
        this.plateNumber = plate;
    }

    public String getPlate() {
        return plateNumber;
    }
}


// CUSTOMER CLASS
class Customer {

    private String name;
    private Vehicle vehicle;

    public Customer(String name, Vehicle vehicle) {
        this.name = name;
        this.vehicle = vehicle;
    }

    public Reservation createReservation() {

        String message = name + " reserved for vehicle: "
                + vehicle.getPlate() + "\n";

        return new Reservation(this, vehicle, message);
    }

    public String makePayment(Payment payment) {
        return payment.processPayment();
    }
}


// RESERVATION CLASS
class Reservation {

    private Customer customer;
    private Vehicle vehicle;
    private String reservationMessage;

    public Reservation(Customer c, Vehicle v, String message) {
        customer = c;
        vehicle = v;
        reservationMessage = message;
    }

    public String assignParkingSlot() {

        return reservationMessage
                + "Parking slot assigned successfully.\n";
    }
}


// PAYMENT CLASS
class Payment {

    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public String processPayment() {
        return "Payment processed: ₱" + amount + "\n";
    }

    public double getAmount() {
        return amount;
    }
}


// RECEIPT CLASS
class Receipt {

    private Payment payment;

    public Receipt(Payment p) {
        payment = p;
    }

    public String showReceipt() {

        return "[RECEIPT] Amount Paid: ₱"
                + payment.getAmount()
                + " — Thank You!\n";
    }
}
