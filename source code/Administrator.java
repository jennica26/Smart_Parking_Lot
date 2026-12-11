public class Administrator extends User {
    private int admin_id;
    private String adminLevel;

    public Administrator(int user_id, String name, String email, String password,
                        int admin_id, String adminLevel) {
        super(user_id, name, email, password);
        this.admin_id = admin_id;
        this.adminLevel = adminLevel;
    }

    public int getAdmin_id() { return admin_id; }
    public String getAdminLevel() { return adminLevel; }
    public void setAdminLevel(String adminLevel) { this.adminLevel = adminLevel; }

    public void manageUsers() { }
    public void setRates() { }
    public void setDiscounts() { }
    public void setPenalties() { }
    public void viewAnalytics() { }
    public void generateReports() { }
}
