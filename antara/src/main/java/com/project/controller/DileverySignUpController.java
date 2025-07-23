package com.project.controller;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class DileverySignUpController {
     private static final String API_KEY="AIzaSyAMP01TkqNcggm6sdPbj-5TYzrik1N5QrQ";
    
    public static boolean DsignUp(String Demail, String Dpassword) {
        try {
            URL url = new URL(
                    "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key="+API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            String payload = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}", Demail, Dpassword);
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
}

