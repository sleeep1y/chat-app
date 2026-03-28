package uz.pdp.homework_10;

public class ForThings {
    private String password;
    private String username;
    private Role role;

    public ForThings() {
    }

    public ForThings(String password, String username, Role role) {
        this.password = password;
        this.username = username;
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "ForThings{" +
                "password='" + password + '\'' +
                ", username='" + username + '\'' +
                ", role=" + role +
                '}';
    }
}
