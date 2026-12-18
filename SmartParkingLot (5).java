import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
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
            System.out.println("[2] Staff View & Reports");
            System.out.println("[3] Exit");
            System.out.print("Enter choice: ");

            choice = readInt(input);

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer Name: ");
                    String name = input.nextLine();

                    System.out.print("Is this a student? (yes/no): ");
                    boolean isStudent =
                        input.nextLine().equalsIgnoreCase("yes");

                    System.out.print("Enter Vehicle Plate: ");
                    String plate = input.nextLine();

                    System.out.print("Vehicle Size (Small/Medium/Large): ");
                    String size = input.nextLine();

                    System.out.print("Parking Time Limit (Hours): ");
                    int timeLimit = readInt(input);

                    System.out.println("\n--- PAYMENT METHOD ---");
                    System.out.println("[1] Cash");
                    System.out.println("[2] GCash");
                    System.out.println("[3] Bank Transfer");
                    System.out.print("Choose Payment Method: ");

                    int paymentChoice = readInt(input);

                    System.out.println(app.startParking(
                        name, isStudent, plate, size,
                        timeLimit, paymentChoice
                    ));
                    break;

                case 2:
                    int staffChoice;

                    do {
                        System.out.println("\n===== STAFF MENU =====");
                        System.out.println("[1] View Parking Status");
                        System.out.println("[2] Check-out Vehicle");
                        System.out.println("[3] Parking Summary Report");
                        System.out.println("[4] Back to Main Menu");
                        System.out.print("Enter choice: ");

                        staffChoice = readInt(input);

                        switch (staffChoice) {

                            case 1:
                                System.out.println(app.getStaffView());
                                break;

                            case 2:
                                System.out.print("Enter Reservation ID: ");
                                int id = readInt(input);
                                System.out.println(
                                    app.checkOutReservation(id)
                                );
                                break;

                            case 3:
                                System.out.println(
                                    app.generateSummaryReport()
                                );
                                break;

                            case 4:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice.");
                        }

                    } while (staffChoice != 4);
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

    private static int readInt(Scanner input) {
        while (!input.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            input.nextLine();
        }

        int value = input.nextInt();
        input.nextLine();
        return value;
    }
}



class SmartParkingApp {

    private final ParkingLot parkingLot;
    private final ArrayList<Reservation> reservations;
    private final ArrayList<Reservation> waitingQueue;
    private final ParkingFeePolicy feePolicy;

    private int nextReservationId = 1;

    public SmartParkingApp() {

        parkingLot = new ParkingLot();
        reservations = new ArrayList<>();
        waitingQueue = new ArrayList<>();

        feePolicy = new StandardParkingFeePolicy();
    }

    // CUSTOMER PARKING
    public String startParking(
        String name,
        boolean isStudent,
        String plate,
        String size,
        int timeLimit,
        int paymentChoice
    ) {

        if (name.trim().isEmpty() || plate.trim().isEmpty()) {
            return "Customer name and plate number are required.";
        }

        if (timeLimit <= 0) {
            return "Invalid parking time limit.";
        }

        String normalizedSize = size.trim().toLowerCase();

        if (!normalizedSize.equals("small")
            && !normalizedSize.equals("medium")
            && !normalizedSize.equals("large")) {

            return "Invalid vehicle size.";
        }

        PaymentMethod payment =
            PaymentMethodFactory.create(paymentChoice);

        if (payment == null) {
            return "Invalid payment method.";
        }

        DiscountPolicy discount = isStudent
            ? new StudentDiscountPolicy()
            : new NoDiscountPolicy();

        Vehicle vehicle = new Vehicle(plate, normalizedSize);

        Customer customer = new Customer(
            name, vehicle, discount
        );

        ParkingSlot slot =
            parkingLot.assignBestFittingSlot(vehicle);

        Reservation reservation = new Reservation(
            nextReservationId++,
            customer,
            vehicle,
            slot,
            timeLimit,
            payment
        );

        reservations.add(reservation);

        StringBuilder result = new StringBuilder();

        result.append("\n===== PARKING PROCESS =====\n");
        result.append(parkingLot.displayAvailableSlots());

        if (slot != null) {

            result.append("Customer: ").append(name).append("\n");
            result.append("Vehicle: ").append(plate).append("\n");
            result.append("Vehicle Size: ").append(normalizedSize).append("\n");

            result.append("Assigned Slot: ")
                  .append(slot.getSlotNumber()).append("\n");

            result.append("Time Limit: ")
                  .append(timeLimit).append(" hours\n");

            result.append("Payment Method: ")
                  .append(payment.getName()).append("\n");

            result.append("Discount: ")
                  .append(discount.getName()).append("\n");

            result.append("Reservation ID: ")
                  .append(reservation.getReservationId()).append("\n");

            result.append("Status: OCCUPIED\n");

        } else {

            // Add to waiting queue only if no compatible slot exists.
            reservation.setStatus("WAITING");
            waitingQueue.add(reservation);

            result.append("No available compatible parking slot.\n");
            result.append("Customer added to Waiting Queue.\n");

            result.append("Reservation ID: ")
                  .append(reservation.getReservationId()).append("\n");

            result.append("Payment will be processed after parking is completed.\n");
        }

        result.append("===== TRANSACTION COMPLETE =====\n");

        return result.toString();
    }


    // STAFF VIEW
    public String getStaffView() {

        StringBuilder result = new StringBuilder();

        result.append("\n===== STAFF PARKING DASHBOARD =====\n");

        result.append("\n--- PARKING SLOT STATUS ---\n");

        for (ParkingSlot slot : parkingLot.getSlots()) {

            result.append("Slot ")
                  .append(slot.getSlotNumber())
                  .append(" (").append(slot.getSize()).append("): ")
                  .append(slot.getStatus()).append("\n");
        }

        result.append("\n--- PARKING USAGE ---\n");

        result.append("Total Slots: ")
              .append(parkingLot.getTotalSlots()).append("\n");

        result.append("Available: ")
              .append(parkingLot.countByStatus("AVAILABLE")).append("\n");

        result.append("Occupied: ")
              .append(parkingLot.countByStatus("OCCUPIED")).append("\n");

        result.append("\n--- ACTIVE PARKING ---\n");

        boolean found = false;

        for (Reservation r : reservations) {

            if (r.isActive()) {

                found = true;

                result.append("ID: ")
                      .append(r.getReservationId()).append("\n");

                result.append("Customer: ")
                      .append(r.getCustomer().getName()).append("\n");

                result.append("Vehicle: ")
                      .append(r.getVehicle().getPlate()).append("\n");

                result.append("Slot: ")
                      .append(r.getSlotNumber()).append("\n");

                result.append("Time Limit: ")
                      .append(r.getTimeLimitHours()).append(" hours\n");

                result.append("Payment: ")
                      .append(r.getPaymentMethodName()).append("\n");

                result.append("Status: ")
                      .append(r.getStatus()).append("\n");

                result.append("-------------------------\n");
            }
        }

        if (!found) {
            result.append("No active parking.\n");
        }

        result.append("\n--- WAITING QUEUE ---\n");

        if (waitingQueue.isEmpty()) {

            result.append("No customers waiting.\n");

        } else {

            for (Reservation r : waitingQueue) {

                result.append("ID: ")
                      .append(r.getReservationId());

                result.append(" | Customer: ")
                      .append(r.getCustomer().getName());

                result.append(" | Vehicle: ")
                      .append(r.getVehicle().getPlate());

                result.append(" | Size: ")
                      .append(r.getVehicle().getSize()).append("\n");
            }
        }

        return result.toString();
    }


    // CHECK-OUT
    public String checkOutReservation(int id) {

        for (Reservation r : reservations) {

            if (r.getReservationId() == id && r.isActive()) {

                String receipt = r.completeParking(feePolicy);

                parkingLot.releaseSlot(r.getParkingSlot());

                // Automatically assign the newly available compatible slot.
                return receipt + assignWaitingCustomers();
            }
        }

        return "Reservation not found or already checked out.";
    }


    // WAITING QUEUE ASSIGNMENT
    private String assignWaitingCustomers() {

        StringBuilder result = new StringBuilder();

        boolean assigned;

        do {
            assigned = false;

            for (int i = 0; i < waitingQueue.size(); i++) {

                Reservation waiting = waitingQueue.get(i);

                ParkingSlot slot =
                    parkingLot.assignBestFittingSlot(waiting.getVehicle());

                if (slot != null) {

                    waiting.assignSlot(slot);

                    waitingQueue.remove(i);

                    result.append("\n===== WAITING QUEUE UPDATE =====\n");

                    result.append("Customer: ")
                          .append(waiting.getCustomer().getName()).append("\n");

                    result.append("Reservation ID: ")
                          .append(waiting.getReservationId()).append("\n");

                    result.append("Assigned Slot: ")
                          .append(slot.getSlotNumber()).append("\n");

                    result.append("Status: OCCUPIED\n");

                    assigned = true;
                    break;
                }
            }

        } while (assigned);

        return result.toString();
    }


    // PARKING SUMMARY REPORT
    public String generateSummaryReport() {

        StringBuilder report = new StringBuilder();

        int completed = 0;
        int active = 0;
        int studentDiscounts = 0;
        int penalties = 0;

        double revenue = 0;
        double discounts = 0;
        double penaltyTotal = 0;

        report.append("\n========== PARKING SUMMARY REPORT ==========\n");

        report.append("Generated: ")
              .append(LocalDateTime.now()).append("\n\n");

        report.append("--- COMPLETED TRANSACTIONS ---\n");

        for (Reservation r : reservations) {

            if (r.isActive()) {
                active++;
            }

            if (r.isCompleted()) {

                completed++;

                revenue += r.getFinalAmount();
                discounts += r.getDiscountAmount();
                penaltyTotal += r.getPenaltyAmount();

                if (r.getDiscountAmount() > 0) {
                    studentDiscounts++;
                }

                if (r.hasPenalty()) {
                    penalties++;
                }

                report.append(r.getSummaryLine()).append("\n");
            }
        }

        report.append("\n--- STATISTICS ---\n");

        report.append("Total Reservations: ")
              .append(reservations.size()).append("\n");

        report.append("Completed Transactions: ")
              .append(completed).append("\n");

        report.append("Currently Parked: ")
              .append(active).append("\n");

        report.append("Waiting Customers: ")
              .append(waitingQueue.size()).append("\n");

        report.append("Total Revenue: ₱")
              .append(String.format("%.2f", revenue)).append("\n");

        report.append("Student Discounts Applied: ")
              .append(studentDiscounts).append("\n");

        report.append("Total Discounts: ₱")
              .append(String.format("%.2f", discounts)).append("\n");

        report.append("Penalty Charges Applied: ")
              .append(penalties).append("\n");

        report.append("Total Penalties: ₱")
              .append(String.format("%.2f", penaltyTotal)).append("\n");

        report.append("============================================\n");

        return report.toString();
    }

    public String exitMessage() {
        return "Thank you for using Smart Parking Lot!";
    }
}



interface ParkingFeePolicy {

    double calculateParkingFee(long minutes);

    double calculatePenalty(long excessMinutes);
}


// STANDARD PARKING FEE
class StandardParkingFeePolicy implements ParkingFeePolicy {

    private final double firstHourRate = 40.00;
    private final double additionalHourRate = 20.00;
    private final double penaltyRate = 100.00;

    public double calculateParkingFee(long minutes) {

        long hours = Math.max(1, (minutes + 59) / 60);

        return firstHourRate
             + (hours - 1) * additionalHourRate;
    }

    public double calculatePenalty(long excessMinutes) {

        if (excessMinutes <= 0) {
            return 0;
        }

        long excessHours = (excessMinutes + 59) / 60;

        return excessHours * penaltyRate;
    }
}



interface DiscountPolicy {

    double calculateDiscount(double parkingFee);

    String getName();
}


// STUDENT DISCOUNT
class StudentDiscountPolicy implements DiscountPolicy {

    private final double discountRate = 0.20;

    public double calculateDiscount(double parkingFee) {
        return parkingFee * discountRate;
    }

    public String getName() {
        return "Student Discount (20%)";
    }
}


// NO DISCOUNT
class NoDiscountPolicy implements DiscountPolicy {

    public double calculateDiscount(double parkingFee) {
        return 0;
    }

    public String getName() {
        return "No Discount";
    }
}



interface PaymentMethod {

    String getName();

    String processPayment(double amount);
}


// CASH
class CashPayment implements PaymentMethod {

    public String getName() {
        return "Cash";
    }

    public String processPayment(double amount) {
        return "Cash payment received: ₱"
             + String.format("%.2f", amount);
    }
}


// GCASH
class GCashPayment implements PaymentMethod {

    public String getName() {
        return "GCash";
    }

    public String processPayment(double amount) {
        return "GCash payment recorded: ₱"
             + String.format("%.2f", amount);
    }
}


// BANK TRANSFER
class BankTransferPayment implements PaymentMethod {

    public String getName() {
        return "Bank Transfer";
    }

    public String processPayment(double amount) {
        return "Bank Transfer payment recorded: ₱"
             + String.format("%.2f", amount);
    }
}


// PAYMENT FACTORY
class PaymentMethodFactory {

    public static PaymentMethod create(int choice) {

        switch (choice) {

            case 1:
                return new CashPayment();

            case 2:
                return new GCashPayment();

            case 3:
                return new BankTransferPayment();

            default:
                return null;
        }
    }
}


class ParkingLot {

    private final ArrayList<ParkingSlot> slots;

    public ParkingLot() {

        slots = new ArrayList<>();

        for (int i = 1; i <= 4; i++) {
            slots.add(new ParkingSlot(i, "small"));
        }

        for (int i = 5; i <= 8; i++) {
            slots.add(new ParkingSlot(i, "medium"));
        }

        for (int i = 9; i <= 12; i++) {
            slots.add(new ParkingSlot(i, "large"));
        }
    }

    public ArrayList<ParkingSlot> getSlots() {
        return slots;
    }

    public int getTotalSlots() {
        return slots.size();
    }

    public int countByStatus(String status) {

        int count = 0;

        for (ParkingSlot slot : slots) {

            if (slot.getStatus().equals(status)) {
                count++;
            }
        }

        return count;
    }

    public String displayAvailableSlots() {
        return "Available Slots: "
             + countByStatus("AVAILABLE") + "\n";
    }

    // First-fit assignment with vehicle-size compatibility.
    public ParkingSlot assignBestFittingSlot(Vehicle vehicle) {

        for (ParkingSlot slot : slots) {

            if (slot.getStatus().equals("AVAILABLE")
                && slot.getSize().equals(vehicle.getSize())) {

                slot.setStatus("OCCUPIED");

                return slot;
            }
        }

        return null;
    }

    public void releaseSlot(ParkingSlot slot) {

        if (slot != null) {
            slot.setStatus("AVAILABLE");
        }
    }
}



class ParkingSlot {

    private final int slotNumber;
    private final String size;
    private String status;

    public ParkingSlot(int number, String size) {

        this.slotNumber = number;
        this.size = size;
        this.status = "AVAILABLE";
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public String getSize() {
        return size;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}


class Vehicle {

    private final String plate;
    private final String size;

    public Vehicle(String plate, String size) {

        this.plate = plate;
        this.size = size;
    }

    public String getPlate() {
        return plate;
    }

    public String getSize() {
        return size;
    }
}


class Customer {

    private final String name;
    private final Vehicle vehicle;
    private final DiscountPolicy discountPolicy;

    public Customer(
        String name,
        Vehicle vehicle,
        DiscountPolicy discountPolicy
    ) {

        this.name = name;
        this.vehicle = vehicle;
        this.discountPolicy = discountPolicy;
    }

    public String getName() {
        return name;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public DiscountPolicy getDiscountPolicy() {
        return discountPolicy;
    }
}



class Reservation {

    private final int reservationId;
    private final Customer customer;
    private final Vehicle vehicle;

    private ParkingSlot parkingSlot;

    private final int timeLimitHours;
    private final PaymentMethod paymentMethod;

    private LocalDateTime timeIn;
    private LocalDateTime timeOut;

    private double parkingFee;
    private double discountAmount;
    private double penaltyAmount;
    private double finalAmount;

    private boolean active;
    private boolean completed;

    private String status;

    public Reservation(
        int id,
        Customer customer,
        Vehicle vehicle,
        ParkingSlot slot,
        int timeLimit,
        PaymentMethod payment
    ) {

        this.reservationId = id;
        this.customer = customer;
        this.vehicle = vehicle;
        this.parkingSlot = slot;
        this.timeLimitHours = timeLimit;
        this.paymentMethod = payment;

        this.timeIn = slot == null ? null : LocalDateTime.now();
        this.timeOut = null;

        this.parkingFee = 0;
        this.discountAmount = 0;
        this.penaltyAmount = 0;
        this.finalAmount = 0;

        this.active = slot != null;
        this.completed = false;

        this.status = slot == null ? "WAITING" : "OCCUPIED";
    }


    // CHECK-OUT AND COMPUTE PARKING FEE
    public String completeParking(ParkingFeePolicy feePolicy) {

        if (!active || parkingSlot == null) {
            return "Reservation is not currently parked.";
        }

        timeOut = LocalDateTime.now();

        long parkedMinutes = Math.max(
            1,
            ChronoUnit.MINUTES.between(timeIn, timeOut)
        );

        long allowedMinutes = timeLimitHours * 60L;

        long excessMinutes = Math.max(
            0,
            parkedMinutes - allowedMinutes
        );

        // SHOULD #5: Parking fee computation.
        parkingFee = feePolicy.calculateParkingFee(parkedMinutes);

        // SHOULD #6: Excess-time penalty.
        penaltyAmount = feePolicy.calculatePenalty(excessMinutes);

        // SHOULD #7: Student discount computation.
        discountAmount = customer.getDiscountPolicy()
            .calculateDiscount(parkingFee);

        finalAmount = parkingFee
                    - discountAmount
                    + penaltyAmount;

        // SHOULD #8: Payment method recording and processing.
        String paymentResult =
            paymentMethod.processPayment(finalAmount);

        active = false;
        completed = true;
        status = "COMPLETED";

        return createReceipt(parkedMinutes, paymentResult);
    }


    // RECEIPT
    private String createReceipt(
        long minutes,
        String paymentResult
    ) {

        StringBuilder receipt = new StringBuilder();

        receipt.append("\n========== PARKING RECEIPT ==========\n");

        receipt.append("Reservation ID: ")
               .append(reservationId).append("\n");

        receipt.append("Customer: ")
               .append(customer.getName()).append("\n");

        receipt.append("Vehicle: ")
               .append(vehicle.getPlate()).append("\n");

        receipt.append("Parking Slot: ")
               .append(getSlotNumber()).append("\n");

        receipt.append("Time In: ").append(timeIn).append("\n");

        receipt.append("Time Out: ").append(timeOut).append("\n");

        receipt.append("Parked Duration: ")
               .append(minutes).append(" minutes\n");

        receipt.append("Parking Fee: ₱")
               .append(String.format("%.2f", parkingFee)).append("\n");

        receipt.append("Student Discount: -₱")
               .append(String.format("%.2f", discountAmount)).append("\n");

        receipt.append("Penalty: ₱")
               .append(String.format("%.2f", penaltyAmount)).append("\n");

        receipt.append("Payment Method: ")
               .append(paymentMethod.getName()).append("\n");

        receipt.append("-------------------------------------\n");

        receipt.append("TOTAL AMOUNT: ₱")
               .append(String.format("%.2f", finalAmount)).append("\n");

        receipt.append(paymentResult).append("\n");

        receipt.append("Status: COMPLETED\n");

        receipt.append("=====================================\n");

        return receipt.toString();
    }


    // ASSIGN A SLOT TO A WAITING CUSTOMER
    public void assignSlot(ParkingSlot slot) {

        this.parkingSlot = slot;
        this.timeIn = LocalDateTime.now();
        this.active = true;
        this.completed = false;
        this.status = "OCCUPIED";
    }


    // GETTERS AND SETTERS
    public int getReservationId() {
        return reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public int getTimeLimitHours() {
        return timeLimitHours;
    }

    public String getPaymentMethodName() {
        return paymentMethod.getName();
    }

    public String getSlotNumber() {

        if (parkingSlot == null) {
            return "Not Assigned";
        }

        return String.valueOf(parkingSlot.getSlotNumber());
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTimeIn() {
        return timeIn;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isCompleted() {
        return completed;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getPenaltyAmount() {
        return penaltyAmount;
    }

    public boolean hasPenalty() {
        return penaltyAmount > 0;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSummaryLine() {

        return String.format(
            "ID: %d | Customer: %s | Fee: ₱%.2f | Discount: ₱%.2f | Penalty: ₱%.2f | Total: ₱%.2f | Payment: %s",
            reservationId,
            customer.getName(),
            parkingFee,
            discountAmount,
            penaltyAmount,
            finalAmount,
            paymentMethod.getName()
        );
    }
}