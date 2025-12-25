package models;

public abstract class User {
    private static int lastId = 0;

    private int id;
    private String username;
    private String password;
    private String email;

    public User(String username, String password, String email) {
        this.id = ++lastId;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public abstract void displayMenu();

    public static int getLastId() {
        return lastId;
    }

    public static void setLastId(int id) {
        lastId = id;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}