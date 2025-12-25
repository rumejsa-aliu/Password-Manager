package services;

import models.*;
import java.util.*;
import java.util.stream.Collectors;

public class CredentialService {
    private List<Credential> credentials;

    public CredentialService() {
        credentials = new ArrayList<>();
    }

    public void addCredential(Credential credential) {
        credentials.add(credential);
    }

    public List<Credential> getUserCredentials(int userId) {
        return credentials.stream()
                .filter(c -> c.getUserId() == userId)
                .collect(Collectors.toList());
    }

    public Credential getCredentialById(int id, int userId) {
        return credentials.stream()
                .filter(c -> c.getId() == id && c.getUserId() == userId)
                .findFirst()
                .orElse(null);
    }

    public boolean updateCredential(int id, int userId, String newName,
                                    String newUsername, String newPassword) {
        Credential credential = getCredentialById(id, userId);
        if (credential != null) {
            credential.setName(newName);
            credential.setUsername(newUsername);
            credential.setEncryptedPassword(newPassword);
            credential.setUpdatedAt(java.time.LocalDateTime.now());
            return true;
        }
        return false;
    }

    public boolean deleteCredential(int id, int userId) {
        return credentials.removeIf(c -> c.getId() == id && c.getUserId() == userId);
    }

    public List<Credential> searchCredentials(int userId, String searchTerm) {
        return credentials.stream()
                .filter(c -> c.getUserId() == userId &&
                        (c.getName().toLowerCase().contains(searchTerm.toLowerCase()) ||
                                c.getUsername().toLowerCase().contains(searchTerm.toLowerCase())))
                .collect(Collectors.toList());
    }

    public List<Credential> getAllCredentials() {
        return new ArrayList<>(credentials);
    }

    public int getTotalCredentials() {
        return credentials.size();
    }
}