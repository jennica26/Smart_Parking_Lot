
public class Staff extends User {
    private int staff_id;
    private String assignedArea;

    public Staff(int user_id, String name, String email, String password,
            int staff_id, String assignedArea) {
        super(user_id, name, email, password);
        this.staff_id = staff_id;
        this.assignedArea = assignedArea;
    }

    public int getStaff_id() {
        return staff_id;
    }

    public String getAssignedArea() {
        return assignedArea;
    }

    public void setAssignedArea(String assignedArea) {
        this.assignedArea = assignedArea;
    }

    public void verifyCheckIn() {
    }

    public void monitorCapacity() {
    }

    public void manageSlots() {
    }

    public void generateReport() {
    }

    @Override
    public void displayRole() {
        System.out.println(getName() + " is a Staff member.");
    }

    @Override
    public void performAction() {
        System.out.println(
                getName() + " can verify check-ins, monitor parking capacity, manage slots, and generate reports.");
    }
}
