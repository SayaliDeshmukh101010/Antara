package com.project.controller;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Base64;

public class GeminiAPI {
    private static final String API_KEY = "AIzaSyB1mK0MWaNHtKiSahASyNaoL90_6PkZXlI";
    private static final String GEMINI_PROMPT = 
        "You are an expert Vedic astrologer. Analyze this kundli and provide a detailed reading including:\n" +
        "1. Planetary positions and their significance\n" +
        "2. Strengths and weaknesses in the chart\n" +
        "3. Career prospects\n" +
        "4. Relationship compatibility\n" +
        "5. Health predictions\n" +
        "6. Remedies if any challenging aspects are found\n" +
        "7. Suggest gemstones based on kundli\n\n" +
        "Give the reading in well-organized sections with positive, constructive advice.\n";

    public static String getKundliAnalysisFromImage(File kundliImageFile) {
        try {
            String base64Image = encodeFileToBase64(kundliImageFile);
            return askGeminiImage(base64Image);
        } catch (Exception e) {
            e.printStackTrace();
            return "Error analyzing kundli image: " + e.getMessage();
        }
    }

    public static String askGeminiImage(String base64Image) {
        try {
            URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            String jsonInput = "{"
                    + "\"contents\": [{"
                    + "  \"parts\": ["
                    + "    {\"text\": \"" + GEMINI_PROMPT.replace("\"", "\\\"") + "\"},"
                    + "    {\"inlineData\": {"
                    + "      \"mimeType\": \"image/png\","
                    + "      \"data\": \"" + base64Image + "\""
                    + "    }}"
                    + "  ]"
                    + "}]"
                    + "}";

            try (OutputStream os = conn.getOutputStream()) {
                os.write(jsonInput.getBytes("utf-8"));
            }

            InputStream is = (conn.getResponseCode() == 200) ? conn.getInputStream() : conn.getErrorStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is, "utf-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                response.append(line.trim());
            }

            JSONObject obj = new JSONObject(response.toString());
            if (obj.has("error")) {
                JSONObject err = obj.getJSONObject("error");
                return "Error: " + err.getString("message");
            }

            JSONArray candidates = obj.getJSONArray("candidates");
            JSONObject content = candidates.getJSONObject(0).getJSONObject("content");
            JSONArray parts = content.getJSONArray("parts");
            return parts.getJSONObject(0).getString("text").trim();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }

    private static String encodeFileToBase64(File file) throws IOException {
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] bytes = fis.readAllBytes();
            return Base64.getEncoder().encodeToString(bytes);
        }
    }

    public static String askGeminiText(String userPrompt) {
    try {
        URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY);

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        conn.setDoOutput(true);

        String jsonInput = "{"
                + "\"contents\": [{"
                + "  \"parts\": [{\"text\": \"" + userPrompt.replace("\"", "\\\"") + "\"}]"
                + "}]"
                + "}";

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonInput.getBytes("utf-8"));
        }

        InputStream is = (conn.getResponseCode() == 200) ? conn.getInputStream() : conn.getErrorStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(is, "utf-8"));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            response.append(line.trim());
        }

        JSONObject obj = new JSONObject(response.toString());
        if (obj.has("error")) {
            JSONObject err = obj.getJSONObject("error");
            return "Error: " + err.getString("message");
        }

        JSONArray candidates = obj.getJSONArray("candidates");
        JSONObject content = candidates.getJSONObject(0).getJSONObject("content");
        JSONArray parts = content.getJSONArray("parts");
        return parts.getJSONObject(0).getString("text").trim();

    } catch (Exception e) {
        e.printStackTrace();
        return "Error: " + e.getMessage();
    }
}

}
