package com.project.config;


import java.io.FileInputStream;
import java.io.IOException;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;

import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

public class FirebaseIntialization {
    public static Firestore db;

    public static void initialize() {
        try {
            FileInputStream serviceAccount = new FileInputStream(
                    "antara\\src\\main\\resources\\antara-1b537-firebase-adminsdk-fbsvc-ce47065343.json");

            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp.initializeApp(options);
            db = FirestoreClient.getFirestore();
            System.out.println("Firebase Initialized Successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
