public class Customer extends User {
    private int customer_id;
    private boolean discountEligible;
    private String TypeofPersonEligible;

    public Customer(int user_id, String name, String email, String password,
            int customer_id, boolean discountEligible, String TypeofPersonEligible) {
        super(user_id, name, email, password);
        this.customer_id = customer_id;
        this.discountEligible = discountEligible;
        this.TypeofPersonEligible = TypeofPersonEligible;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public boolean isDiscountEligible() {
        return discountEligible;
    }

    public String getTypeofPersonEligible() {
        return TypeofPersonEligible;
    }

    public void setDiscountEligible(boolean eligible) {
        this.discountEligible = eligible;
    }

    public void setTypeofPersonEligible(String type) {
        this.TypeofPersonEligible = type;
    }

    public void reserveSlot() {
    }

    public void checkIn() {
    }

    public void ExtendParking() {
    }

    public void ViewReceipt() {
    }

    public void Payfee() {
    }

}
