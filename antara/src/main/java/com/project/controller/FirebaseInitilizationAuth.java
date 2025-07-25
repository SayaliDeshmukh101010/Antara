package com.project.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.project.config.FirebaseIntialization;



public class FirebaseInitilizationAuth {


    
    private static final String API_KEY = "AIzaSyAMP01TkqNcggm6sdPbj-5TYzrik1N5QrQ";
    private static final String PROJECT_ID = "antara-1b537";
    //private static final String document = LoginView.mailId;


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
            URL url = new URL(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key="+API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            String payload = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", email, password);
            OutputStream os = null;
            os = conn.getOutputStream();
            os.write(payload.getBytes());
            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                return true;
            } else {
                BufferedReader br = new BufferedReader(
                        new InputStreamReader(conn.getErrorStream()));
                StringBuilder response = new StringBuilder();
                String temp = br.readLine();
                while (temp != null) {
                    response.append(temp);
                    temp = br.readLine();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;

        }
        return true;

    }

    public void addUserToFirebase(String collectionName, String docId, Map map) {

         FirebaseIntialization.db.collection(collectionName).document(docId).set(map);
        System.out.println("data added to firestore");

    }

    // get all data
    public List<QueryDocumentSnapshot> getAllDocuments(String collectionName) throws Exception {
        List<QueryDocumentSnapshot> documents = FirebaseIntialization.db.collection(collectionName).get().get().getDocuments();
        //System.out.println(document);
        return documents;

    }
}

