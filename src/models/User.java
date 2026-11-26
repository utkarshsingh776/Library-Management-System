package models;

public class User {
    private int id;
    private String fullName;
    private String email;
    private String passwordHash;
    private String role;
    private String createdAt;
    
    public User(int id, String fullName, String email, String passwordHash, String role, String createdAt) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = createdAt;
    }
    public int getId() {
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getFullName() {
        return fullName;
    }
    public String getEmail() {
        return email;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public String getRole() {
        return role;
    }
    public String getCreatedAt() {
        return createdAt;
    }
}