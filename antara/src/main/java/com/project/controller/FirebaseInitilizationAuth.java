package com.project.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.project.config.FirebaseIntialization;

public class FirebaseInitilizationAuth {
    private static final String API_KEY = "AIzaSyAMP01TkqNcggm6sdPbj-5TYzrik1N5QrQ";
    private static final String PROJECT_ID = "antara-1b537";
    private static String loggedInUserEmail = null;
    private static Map<String, String> currentUserData = new HashMap<>();
    private static final String CUSTOMER_COLLECTION = "Customer";
    private static final String USERS_COLLECTION = "Users";

    public static boolean AuthsignIn(String email, String password) {
        try {
            URL url = new URL(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String payload = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes());
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) {
                System.out.println("✅ Firebase login successful");
                loggedInUserEmail = email;
                setCurrentUser(email, email.split("@")[0]);
                return true;
            } else {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream()))) {
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }
                    System.out.println("❌ Login Error Response: " + response.toString());
                }
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean AuthsignUp(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key="+API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            
            String payload = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);
            
            try (OutputStream os = conn.getOutputStream()) {
                os.write(payload.getBytes());
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                return true;
            } else {
                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream()))) {
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        response.append(line);
                    }
                    System.out.println("❌ Signup Error: " + response.toString());
                }
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean userExists(String email) {
        try {
            DocumentSnapshot document = FirebaseIntialization.db.collection(USERS_COLLECTION)
                    .document(email)
                    .get()
                    .get();
            return document.exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addUserToFirebase(String collectionName, String docId, Map<String, Object> data) {
        try {
            FirebaseIntialization.db.collection(collectionName)
                    .document(docId)
                    .set(data)
                    .get(); // Wait for completion
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
        try {
            ApiFuture<QuerySnapshot> query = FirebaseIntialization.db.collection(collectionName).get();
            QuerySnapshot querySnapshot = query.get();
            return querySnapshot.getDocuments();
        } catch (InterruptedException | ExecutionException e) {
            throw new Exception("Error getting documents from " + collectionName, e);
        }
    }

    public static String getCurrentUserEmail() {
        return loggedInUserEmail != null ? loggedInUserEmail : "guest@example.com";
    }

    public static String getCurrentUserName() {
        return loggedInUserEmail != null ? loggedInUserEmail.split("@")[0] : "Guest User";
    }

    public static void setCurrentUser(String email, String name) {
        currentUserData.put("email", email);
        currentUserData.put("name", name);
    }

    public static void clearCurrentUser() {
        currentUserData.clear();
        loggedInUserEmail = null;
    }

    public static Map<String, String> getCurrentUserData() {
        return new HashMap<>(currentUserData);
    }

    public static boolean createUserRecord(String email, String name, String role) {
        try {
            Map<String, Object> userData = new HashMap<>();
            userData.put("email", email);
            userData.put("name", name);
            userData.put("role", role);
            userData.put("status", "Active");
            userData.put("createdAt", FieldValue.serverTimestamp());

            FirebaseIntialization.db.collection(USERS_COLLECTION)
                    .document(email)
                    .set(userData)
                    .get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean createCustomerRecord(String email, String name, Map<String, Object> additionalData) {
        try {
            Map<String, Object> customerData = new HashMap<>();
            customerData.put("CustomerEmail", email);
            customerData.put("CustomerName", name);
            customerData.putAll(additionalData);
            customerData.put("createdAt", FieldValue.serverTimestamp());

            FirebaseIntialization.db.collection(CUSTOMER_COLLECTION)
                    .document(email)
                    .set(customerData)
                    .get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateDocument(String collectionName, String docId, Map<String, Object> updates) {
        try {
            FirebaseIntialization.db.collection(collectionName)
                    .document(docId)
                    .update(updates)
                    .get(); // Wait for completion
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Fetches customer address information asynchronously
     * @param customerEmail The email of the customer to fetch address for
     * @return CompletableFuture containing a Map with address fields or null if not found
     */
   public CompletableFuture<Map<String, String>> getCustomerAddress(String customerEmail) {
    CompletableFuture<Map<String, String>> future = new CompletableFuture<>();
    
    try {
        ApiFuture<DocumentSnapshot> documentFuture = FirebaseIntialization.db.collection(CUSTOMER_COLLECTION)
            .document(customerEmail)
            .get();
            
        documentFuture.addListener(() -> {
            try {
                DocumentSnapshot documentSnapshot = documentFuture.get();
                if (documentSnapshot.exists()) {
                    Map<String, String> addressData = new HashMap<>();
                    // Add all address-related fields if they exist
                    if (documentSnapshot.contains("address")) {
                        addressData.put("address", documentSnapshot.getString("address"));
                    }
                    if (documentSnapshot.contains("city")) {
                        addressData.put("city", documentSnapshot.getString("city"));
                    }
                    if (documentSnapshot.contains("state")) {
                        addressData.put("state", documentSnapshot.getString("state"));
                    }
                    if (documentSnapshot.contains("zipCode")) {
                        addressData.put("zipCode", documentSnapshot.getString("zipCode"));
                    }
                    if (documentSnapshot.contains("country")) {
                        addressData.put("country", documentSnapshot.getString("country"));
                    }
                    future.complete(addressData.isEmpty() ? null : addressData);
                } else {
                    future.complete(null);
                }
            } catch (Exception e) {
                future.completeExceptionally(e);
            }
        }, Runnable::run); // Execute listener on current thread
        
    } catch (Exception e) {
        future.completeExceptionally(e);
    }
    
    return future;
}
}