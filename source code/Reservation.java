import java.time.LocalDate;
import java.time.LocalDateTime;

public class Reservation {
    private int reservation_id;
    private LocalDate dateReserved;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private String status;

    public Reservation(int reservation_id, LocalDate dateReserved, LocalDateTime arrivalTime,
                      LocalDateTime departureTime, String status) {
        this.reservation_id = reservation_id;
        this.dateReserved = dateReserved;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.status = status;
    }

    public int getReservation_id() { return reservation_id; }
    public LocalDate getDateReserved() { return dateReserved; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public String getStatus() { return status; }

    public void createReservation() { }
    public void cancelReservation() { status = "Cancelled"; }
    public void extendReservation(LocalDateTime newDepartureTime) { departureTime = newDepartureTime; }
    public void confirmArrival() { status = "Arrived"; }
}
