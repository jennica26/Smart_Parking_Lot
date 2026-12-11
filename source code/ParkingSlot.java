public class ParkingSlot {
    private String slotid;
    private String slotSize;
    private String status;
    private int level;

    public ParkingSlot(String slotid, String slotSize, String status, int level) {
        this.slotid = slotid;
        this.slotSize = slotSize;
        this.status = status;
        this.level = level;
    }

    public String getSlotid() { return slotid; }
    public String getSlotSize() { return slotSize; }
    public String getStatus() { return status; }
    public int getLevel() { return level; }
    public void assignSlot() { status = "Occupied"; }
    public void releaseSlot() { status = "Available"; }
    public void updateStatus(String status) { this.status = status; }
}
