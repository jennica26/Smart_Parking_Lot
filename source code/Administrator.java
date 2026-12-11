
public class Administrator extends User {
    private int admin_id;
    private String adminLevel;

    public Administrator(int user_id, String name, String email, String password,
            int admin_id, String adminLevel) {
        super(user_id, name, email, password);
        this.admin_id = admin_id;
        this.adminLevel = adminLevel;
    }

    public int getAdmin_id() {
        return admin_id;
    }

    public String getAdminLevel() {
        return adminLevel;
    }

    public void setAdminLevel(String adminLevel) {
        this.adminLevel = adminLevel;
    }

    public void manageUsers() {
    }

    public void setRates() {
    }

    public void setDiscounts() {
    }

    public void setPenalties() {
    }

    public void viewAnalytics() {
    }

    public void generateReports() {
    }

    @Override
    public void displayRole() {
        System.out.println(getName() + " is an Administrator.");
    }

    @Override
    public void performAction() {
        System.out.println(getName() + " can manage users, parking rates, "
                + "discounts, penalties, analytics, and reports.");
    }

    public String getRoleAccess() {
        return "Administrator Access: Manage users, set parking rates, "
                + "manage discounts and penalties, view analytics, "
                + "and generate reports.";
    }
}
