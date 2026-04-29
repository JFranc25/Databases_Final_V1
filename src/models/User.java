package models;

public class User {

    private int userId;
    private String username;
    private String role;
    private String name;
    private String contact;

    public User(int userId, String username, String role, String name, String contact) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.name = name;
        this.contact = contact;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }
}