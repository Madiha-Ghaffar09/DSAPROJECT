
class User {

    private String username;
    private String password;
    private String department;

    public User(String username, String password, String department) {
        this.username = username;
        this.password = password;
        this.department = department;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDepartment() {
        return department;
    }

    // File saving ke liye
    @Override
    public String toString() {
        return username + "," + password + "," + department;
    }
}