package models;

public class DatabaseCredential extends Credential {
    private String host;
    private int port;
    private String databaseType;

    public DatabaseCredential(String name, String username, String encryptedPassword,
                              int userId, String host, int port, String databaseType) {
        super(name, username, encryptedPassword, userId);
        this.host = host;
        this.port = port;
        this.databaseType = databaseType;
    }

    @Override
    public void displayDetails(boolean showPassword) {
        System.out.println("\n🗄️ DATABASE CREDENTIAL");
        System.out.println("Name: " + getName());
        System.out.println("Host: " + host);
        System.out.println("Port: " + port);
        System.out.println("Database Type: " + databaseType);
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
        return "Database";
    }

    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }
    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }
    public String getDatabaseType() { return databaseType; }
    public void setDatabaseType(String databaseType) { this.databaseType = databaseType; }
}