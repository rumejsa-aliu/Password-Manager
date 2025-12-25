package models;

import java.time.LocalDateTime;

public abstract class Credential {
    private static int lastId = 0;

    private int id;
    private String name;
    private String username;
    private String encryptedPassword;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int userId;

    public Credential(String name, String username, String encryptedPassword, int userId) {
        this.id = ++lastId;
        this.name = name;
        this.username = username;
        this.encryptedPassword = encryptedPassword;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.userId = userId;
    }

    public abstract void displayDetails(boolean showPassword);

    public abstract String getType();

    public static int getLastId() { return lastId; }
    public static void setLastId(int id) { lastId = id; }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEncryptedPassword() { return encryptedPassword; }
    public void setEncryptedPassword(String encryptedPassword) { this.encryptedPassword = encryptedPassword; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public int getUserId() { return userId; }
}