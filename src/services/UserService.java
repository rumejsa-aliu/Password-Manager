package services;

import models.*;
import java.util.*;

public class UserService {
    private Map<String, User> users;
    private User currentUser;

    public UserService() {
        users = new HashMap<>();
        initializeDefaultUsers();
    }

    private void initializeDefaultUsers() {
        Admin admin = new Admin("admin", "admin123", "admin@passmanager.com", "ADMIN_KEY_123");
        users.put("admin", admin);

        NormalUser user1 = new NormalUser("user1", "pass123", "user1@example.com");
        users.put("user1", user1);
    }

    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean register(String username, String password, String email, boolean isAdmin) {
        if (users.containsKey(username)) {
            return false;
        }

        User newUser;
        if (isAdmin) {
            newUser = new Admin(username, password, email, "ADMIN_KEY_" + username.toUpperCase());
        } else {
            newUser = new NormalUser(username, password, email);
        }

        users.put(username, newUser);
        return true;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public boolean deleteUser(String username) {
        if (username.equals("admin")) {
            return false;
        }
        return users.remove(username) != null;
    }

    public boolean resetUserPassword(String username, String newPassword) {
        User user = users.get(username);
        if (user != null) {
            user.setPassword(newPassword);
            return true;
        }
        return false;
    }
}