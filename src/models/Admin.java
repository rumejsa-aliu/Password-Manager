package models;

public class Admin extends User {
    private String adminKey;

    public Admin(String username, String password, String email, String adminKey) {
        super(username, password, email);
        this.adminKey = adminKey;
    }

    @Override
    public void displayMenu() {
        System.out.println("\n=== ADMIN PANEL ===");
        System.out.println("1. 👥 View All Users");
        System.out.println("2. 📊 View System Statistics");
        System.out.println("3. 🗑️  Delete User");
        System.out.println("4. 🔐 Reset User Password");
        System.out.println("5. 📋 View All Credentials");
        System.out.println("6. 🚪 Logout");
    }

    public String getAdminKey() { return adminKey; }
}