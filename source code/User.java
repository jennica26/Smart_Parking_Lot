public class User {
    private int user_id;
    private String name;
    private String email;
    private String password;

    public User(int user_id, String name, String email, String password) {
        this.user_id = user_id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public int getUser_id() {
        return user_id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean login(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }

    public void logout() {

    }

    public void updateProfile(String name, String email) {
        this.name = name;
        this.email = email;
    }
}
