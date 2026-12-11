public class ParkingLevel {
    private int levelid;
    private String levelName;

    public ParkingLevel(int levelid, String levelName) {
        this.levelid = levelid;
        this.levelName = levelName;
    }

    public int getLevelid() { return levelid; }
    public String getLevelName() { return levelName; }
    public void setLevelName(String levelName) { this.levelName = levelName; }
    public void addSlot() { }
    public void removeSlot() { }
    public void viewslot() { }
}
