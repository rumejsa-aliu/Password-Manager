package models;

public class GeneralCredential extends Credential {
    private String description;
    private String tags;

    public GeneralCredential(String name, String username, String encryptedPassword,
                             int userId, String description, String tags) {
        super(name, username, encryptedPassword, userId);
        this.description = description;
        this.tags = tags;
    }

    @Override
    public void displayDetails(boolean showPassword) {
        System.out.println("\n📁 GENERAL CREDENTIAL");
        System.out.println("Name: " + getName());
        System.out.println("Description: " + description);
        System.out.println("Tags: " + tags);
        System.out.println("Username: " + getUsername());
        if (showPassword) {
            System.out.println("Password: " + getEncryptedPassword());
        } else {
            System.out.println("Password: ********");
        }
        System.out.println("Created: " + getCreatedAt());
    }

    @Override
    public String getType() {
        return "General";
    }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
}