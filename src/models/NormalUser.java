package models;

public class NormalUser extends User {
    private int credentialCount;

    public NormalUser(String username, String password, String email) {
        super(username, password, email);
        this.credentialCount = 0;
    }

    @Override
    public void displayMenu() {
        System.out.println("\n=== USER DASHBOARD ===");
        System.out.println("1. 👁️  View My Credentials");
        System.out.println("2. ➕ Add New Credential");
        System.out.println("3. 🔍 Search Credentials");
        System.out.println("4. ✏️  Update Credential");
        System.out.println("5. 🗑️  Delete Credential");
        System.out.println("6. 🔐 Generate Password");
        System.out.println("7. 👤 My Profile");
        System.out.println("8. 🚪 Logout");
    }

    public void incrementCredentialCount() { credentialCount++; }
    public void decrementCredentialCount() { credentialCount--; }
    public int getCredentialCount() { return credentialCount; }
}