package models;

public class WebCredential extends Credential {
    private String url;
    private String category;

    public WebCredential(String name, String username, String encryptedPassword,
                         int userId, String url, String category) {
        super(name, username, encryptedPassword, userId);
        this.url = url;
        this.category = category;
    }

    @Override
    public void displayDetails(boolean showPassword) {
        System.out.println("\n🌐 WEB CREDENTIAL");
        System.out.println("Name: " + getName());
        System.out.println("URL: " + url);
        System.out.println("Username: " + getUsername());
        if (showPassword) {
            System.out.println("Password: " + getEncryptedPassword());
        } else {
            System.out.println("Password: ********");
        }
        System.out.println("Category: " + category);
        System.out.println("Created: " + getCreatedAt());
    }

    @Override
    public String getType() {
        return "Web";
    }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}