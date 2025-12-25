package ui;

import models.*;
import services.*;
import java.util.*;
import java.time.LocalDateTime;

public class ConsoleUI {
    private Scanner scanner;
    private UserService userService;
    private CredentialService credentialService;
    private boolean running;

    public ConsoleUI() {
        scanner = new Scanner(System.in);
        userService = new UserService();
        credentialService = new CredentialService();
        running = true;
    }

    public void start() {
        clearScreen();
        printColored("==================================", ConsoleColors.CYAN_BOLD);
        printColored("     PASSWORD MANAGER SYSTEM      ", ConsoleColors.CYAN_BOLD);
        printColored("==================================", ConsoleColors.CYAN_BOLD);

        while (running) {
            if (userService.getCurrentUser() == null) {
                showLoginMenu();
            } else {
                User currentUser = userService.getCurrentUser();
                if (currentUser instanceof Admin) {
                    showAdminMenu();
                } else {
                    showUserMenu();
                }
            }
        }
    }

    private void showLoginMenu() {
        printColored("\n=== MAIN MENU ===", ConsoleColors.YELLOW);
        System.out.println("1. 🔐 Login");
        System.out.println("2. 📝 Register");
        System.out.println("3. ❌ Exit");
        System.out.print("Select option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                running = false;
                printColored("\nGoodbye! 👋", ConsoleColors.GREEN);
                break;
            default:
                printColored("Invalid option!", ConsoleColors.RED);
        }
    }

    private void login() {
        clearScreen();
        printColored("=== LOGIN ===", ConsoleColors.YELLOW);
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (userService.login(username, password)) {
            printColored("Login successful! ✅", ConsoleColors.GREEN);
            pause(1000);
        } else {
            printColored("Invalid credentials! ❌", ConsoleColors.RED);
            pause(1500);
        }
    }

    private void register() {
        clearScreen();
        printColored("=== REGISTER ===", ConsoleColors.YELLOW);
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Register as admin? (yes/no): ");
        boolean isAdmin = scanner.nextLine().equalsIgnoreCase("yes");

        if (userService.register(username, password, email, isAdmin)) {
            printColored("Registration successful! ✅", ConsoleColors.GREEN);
        } else {
            printColored("Username already exists! ❌", ConsoleColors.RED);
        }
        pause(1500);
    }

    private void showAdminMenu() {
        Admin admin = (Admin) userService.getCurrentUser();
        admin.displayMenu();
        System.out.print("Select option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                viewAllUsers();
                break;
            case 2:
                viewSystemStats();
                break;
            case 3:
                deleteUser();
                break;
            case 4:
                resetUserPassword();
                break;
            case 5:
                viewAllCredentials();
                break;
            case 6:
                userService.logout();
                printColored("Logged out successfully!", ConsoleColors.GREEN);
                pause(1000);
                break;
            default:
                printColored("Invalid option!", ConsoleColors.RED);
        }
    }

    private void showUserMenu() {
        NormalUser user = (NormalUser) userService.getCurrentUser();
        user.displayMenu();
        System.out.print("Select option: ");

        int choice = getIntInput();
        switch (choice) {
            case 1:
                viewMyCredentials();
                break;
            case 2:
                addNewCredential();
                break;
            case 3:
                searchCredentials();
                break;
            case 4:
                updateCredential();
                break;
            case 5:
                deleteCredential();
                break;
            case 6:
                generatePassword();
                break;
            case 7:
                showProfile();
                break;
            case 8:
                userService.logout();
                printColored("Logged out successfully!", ConsoleColors.GREEN);
                pause(1000);
                break;
            default:
                printColored("Invalid option!", ConsoleColors.RED);
        }
    }

    private void viewAllUsers() {
        clearScreen();
        printColored("=== ALL USERS ===", ConsoleColors.YELLOW);
        List<User> users = userService.getAllUsers();

        if (users.isEmpty()) {
            printColored("No users found!", ConsoleColors.RED);
        } else {
            System.out.println(String.format("%-5s %-15s %-25s %-10s",
                    "ID", "Username", "Email", "Type"));
            System.out.println("--------------------------------------------------");

            for (User user : users) {
                String type = (user instanceof Admin) ? "Admin" : "User";
                System.out.println(String.format("%-5d %-15s %-25s %-10s",
                        user.getId(), user.getUsername(), user.getEmail(), type));
            }
        }
        waitForEnter();
    }

    private void viewSystemStats() {
        clearScreen();
        printColored("=== SYSTEM STATISTICS ===", ConsoleColors.YELLOW);
        List<User> users = userService.getAllUsers();

        int adminCount = 0;
        int userCount = 0;
        int totalCredentials = credentialService.getTotalCredentials();

        for (User user : users) {
            if (user instanceof Admin) {
                adminCount++;
            } else {
                userCount++;
            }
        }

        System.out.println("Total Users: " + (adminCount + userCount));
        System.out.println("Admins: " + adminCount);
        System.out.println("Normal Users: " + userCount);
        System.out.println("Total Credentials Stored: " + totalCredentials);
        System.out.println("System Date: " + LocalDateTime.now());

        waitForEnter();
    }

    private void viewAllCredentials() {
        clearScreen();
        printColored("=== ALL CREDENTIALS ===", ConsoleColors.YELLOW);
        List<Credential> credentials = credentialService.getAllCredentials();

        if (credentials.isEmpty()) {
            printColored("No credentials found!", ConsoleColors.RED);
        } else {
            for (Credential credential : credentials) {
                credential.displayDetails(false);
                System.out.println("---");
            }
        }
        waitForEnter();
    }

    private void deleteUser() {
        clearScreen();
        printColored("=== DELETE USER ===", ConsoleColors.YELLOW);
        System.out.print("Enter username to delete: ");
        String username = scanner.nextLine();

        if (userService.deleteUser(username)) {
            printColored("User deleted successfully! ✅", ConsoleColors.GREEN);
        } else {
            printColored("Failed to delete user! ❌", ConsoleColors.RED);
        }
        pause(1500);
    }

    private void resetUserPassword() {
        clearScreen();
        printColored("=== RESET USER PASSWORD ===", ConsoleColors.YELLOW);
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine();

        if (userService.resetUserPassword(username, newPassword)) {
            printColored("Password reset successfully! ✅", ConsoleColors.GREEN);
        } else {
            printColored("User not found! ❌", ConsoleColors.RED);
        }
        pause(1500);
    }

    private void viewMyCredentials() {
        clearScreen();
        printColored("=== MY CREDENTIALS ===", ConsoleColors.YELLOW);
        User currentUser = userService.getCurrentUser();
        List<Credential> credentials = credentialService.getUserCredentials(currentUser.getId());

        if (credentials.isEmpty()) {
            printColored("No credentials found!", ConsoleColors.RED);
        } else {
            System.out.println("Show passwords? (yes/no): ");
            boolean showPasswords = scanner.nextLine().equalsIgnoreCase("yes");

            for (Credential credential : credentials) {
                credential.displayDetails(showPasswords);
                if (showPasswords) {
                    String decrypted = EncryptionService.decrypt(credential.getEncryptedPassword());
                    printColored("Decrypted: " + decrypted, ConsoleColors.GREEN);
                }
                System.out.println("---");
            }
        }
        waitForEnter();
    }

    private void addNewCredential() {
        clearScreen();
        printColored("=== ADD NEW CREDENTIAL ===", ConsoleColors.YELLOW);
        System.out.println("What type of credential would you like to add?");
        System.out.println("1. 🌐 Web Credential (Website/App login)");
        System.out.println("2. 🗄️ Database Credential (Database server)");
        System.out.println("3. 📁 General Credential (Other type)");
        System.out.print("Select option: ");

        int typeChoice = getIntInput();
        User currentUser = userService.getCurrentUser();

        System.out.print("Credential Name: ");
        String name = scanner.nextLine();
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        String encryptedPassword = EncryptionService.encrypt(password);

        switch (typeChoice) {
            case 1:
                System.out.print("URL: ");
                String url = scanner.nextLine();
                System.out.print("Category: ");
                String category = scanner.nextLine();
                WebCredential webCredential = new WebCredential(name, username,
                        encryptedPassword, currentUser.getId(), url, category);
                credentialService.addCredential(webCredential);
                ((NormalUser) currentUser).incrementCredentialCount();
                break;

            case 2:
                System.out.print("Host: ");
                String host = scanner.nextLine();
                System.out.print("Port: ");
                int port = getIntInput();
                System.out.print("Database Type (MySQL, PostgreSQL, etc.): ");
                String dbType = scanner.nextLine();
                DatabaseCredential dbCredential = new DatabaseCredential(name, username,
                        encryptedPassword, currentUser.getId(), host, port, dbType);
                credentialService.addCredential(dbCredential);
                ((NormalUser) currentUser).incrementCredentialCount();
                break;

            case 3:
                System.out.print("Description: ");
                String description = scanner.nextLine();
                System.out.print("Tags (comma separated): ");
                String tags = scanner.nextLine();
                GeneralCredential generalCredential = new GeneralCredential(name, username,
                        encryptedPassword, currentUser.getId(), description, tags);
                credentialService.addCredential(generalCredential);
                ((NormalUser) currentUser).incrementCredentialCount();
                break;

            default:
                printColored("Invalid option!", ConsoleColors.RED);
                return;
        }

        printColored("Credential added successfully! ✅", ConsoleColors.GREEN);
        pause(1500);
    }

    private void searchCredentials() {
        clearScreen();
        printColored("=== SEARCH CREDENTIALS ===", ConsoleColors.YELLOW);
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine();

        User currentUser = userService.getCurrentUser();
        List<Credential> results = credentialService.searchCredentials(currentUser.getId(), searchTerm);

        if (results.isEmpty()) {
            printColored("No credentials found!", ConsoleColors.RED);
        } else {
            System.out.println("Found " + results.size() + " credential(s):");
            for (Credential credential : results) {
                credential.displayDetails(false);
                System.out.println("---");
            }
        }
        waitForEnter();
    }

    private void updateCredential() {
        clearScreen();
        printColored("=== UPDATE CREDENTIAL ===", ConsoleColors.YELLOW);
        User currentUser = userService.getCurrentUser();

        System.out.print("Enter credential ID to update: ");
        int id = getIntInput();

        Credential credential = credentialService.getCredentialById(id, currentUser.getId());
        if (credential == null) {
            printColored("Credential not found!", ConsoleColors.RED);
            pause(1500);
            return;
        }

        credential.displayDetails(true);
        System.out.println("\nEnter new details (press enter to keep current):");

        System.out.print("New Name [" + credential.getName() + "]: ");
        String newName = scanner.nextLine();
        if (newName.isEmpty()) newName = credential.getName();

        System.out.print("New Username [" + credential.getUsername() + "]: ");
        String newUsername = scanner.nextLine();
        if (newUsername.isEmpty()) newUsername = credential.getUsername();

        System.out.print("New Password (leave empty to keep): ");
        String newPassword = scanner.nextLine();
        if (newPassword.isEmpty()) {
            newPassword = credential.getEncryptedPassword();
        } else {
            newPassword = EncryptionService.encrypt(newPassword);
        }

        if (credentialService.updateCredential(id, currentUser.getId(), newName, newUsername, newPassword)) {
            printColored("Credential updated successfully! ✅", ConsoleColors.GREEN);
        } else {
            printColored("Failed to update credential! ❌", ConsoleColors.RED);
        }
        pause(1500);
    }

    private void deleteCredential() {
        clearScreen();
        printColored("=== DELETE CREDENTIAL ===", ConsoleColors.YELLOW);
        User currentUser = userService.getCurrentUser();

        System.out.print("Enter credential ID to delete: ");
        int id = getIntInput();

        if (credentialService.deleteCredential(id, currentUser.getId())) {
            ((NormalUser) currentUser).decrementCredentialCount();
            printColored("Credential deleted successfully! ✅", ConsoleColors.GREEN);
        } else {
            printColored("Credential not found! ❌", ConsoleColors.RED);
        }
        pause(1500);
    }

    private void generatePassword() {
        clearScreen();
        printColored("=== PASSWORD GENERATOR ===", ConsoleColors.YELLOW);
        System.out.println("Select password type:");
        System.out.println("1. 🔒 Hard (Random characters)");
        System.out.println("2. 🧠 Memorable (Word-based)");
        System.out.println("3. 📊 Base64 (Encoded)");
        System.out.print("Select option: ");

        int type = getIntInput();
        System.out.print("Enter length (minimum 6): ");
        int length = getIntInput();

        if (length < 6) {
            printColored("Length must be at least 6! Setting to 12.", ConsoleColors.RED);
            length = 12;
        }

        String password = "";
        switch (type) {
            case 1:
                password = PasswordGenerator.generateHardPassword(length);
                break;
            case 2:
                password = PasswordGenerator.generateMemorablePassword(length);
                break;
            case 3:
                password = PasswordGenerator.generateBase64Password(length);
                break;
            default:
                printColored("Invalid option!", ConsoleColors.RED);
                return;
        }

        printColored("\nGenerated Password: " + password, ConsoleColors.GREEN_BOLD);
        printColored("Encrypted Version: " + EncryptionService.encrypt(password), ConsoleColors.CYAN);

        System.out.print("\nUse this password? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            System.out.print("Enter a name for this credential: ");
            String name = scanner.nextLine();

            Credential tempCredential = new GeneralCredential(name, "generated",
                    EncryptionService.encrypt(password), userService.getCurrentUser().getId(),
                    "Auto-generated password", "generated");
            credentialService.addCredential(tempCredential);
            ((NormalUser) userService.getCurrentUser()).incrementCredentialCount();
            printColored("Password saved successfully! ✅", ConsoleColors.GREEN);
        }

        waitForEnter();
    }

    private void showProfile() {
        clearScreen();
        User currentUser = userService.getCurrentUser();
        printColored("=== MY PROFILE ===", ConsoleColors.YELLOW);

        System.out.println("Username: " + currentUser.getUsername());
        System.out.println("Email: " + currentUser.getEmail());
        System.out.println("User ID: " + currentUser.getId());

        if (currentUser instanceof NormalUser) {
            NormalUser user = (NormalUser) currentUser;
            System.out.println("Total Credentials: " + user.getCredentialCount());
        }

        waitForEnter();
    }

    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                printColored("Please enter a valid number!", ConsoleColors.RED);
            }
        }
    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void printColored(String text, String color) {
        System.out.println(color + text + ConsoleColors.RESET);
    }

    private void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
        clearScreen();
    }
}

class ConsoleColors {
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String YELLOW = "\033[0;33m";
    public static final String CYAN = "\033[0;36m";
    public static final String RED_BOLD = "\033[1;31m";
    public static final String GREEN_BOLD = "\033[1;32m";
    public static final String YELLOW_BOLD = "\033[1;33m";
    public static final String CYAN_BOLD = "\033[1;36m";
}