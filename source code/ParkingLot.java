public class ParkingLot {
    private int lotid;
    private String name;
    private int totalSlots;
    private int availableSlots;
    private String status;

    public ParkingLot(int lotid, String name, int totalSlots, int availableSlots, String status) {
        this.lotid = lotid;
        this.name = name;
        this.totalSlots = totalSlots;
        this.availableSlots = availableSlots;
        this.status = status;
    }

    public int getLotid() { return lotid; }
    public String getName() { return name; }
    public int getTotalSlots() { return totalSlots; }
    public int getAvailableSlots() { return availableSlots; }
    public String getStatus() { return status; }
    public boolean checkCapacity() { return availableSlots > 0; }
    public void updateStatus(String status) { this.status = status; }
    public void generateCapacityAlert() { }
    public void setAvailableSlots(int availableSlots) {
        if (availableSlots < 0 || availableSlots > totalSlots) {
            throw new IllegalArgumentException("Available slots must be between 0 and total slots.");
        }
        this.availableSlots = availableSlots;
    }
}
