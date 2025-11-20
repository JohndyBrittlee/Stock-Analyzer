package com.stock.analyzer.service;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

public class NSEIndexToCSV {

    // Base storage folder
    private static final String BASE_PATH = "C:\\My Folder\\Testing\\test";

    public static void main(String[] args) {
        String apiUrl = "https://www.nseindia.com/api/allIndices";

        try {
            // Step 1: Fetch data from NSE API
            String jsonResponse = fetchAPIData(apiUrl);

            // Step 2: Parse JSON
            JSONObject root = new JSONObject(jsonResponse);
            JSONArray dataArray = root.getJSONArray("data");

            // Step 3: Loop through each index
            for (int i = 0; i < dataArray.length(); i++) {
                JSONObject obj = dataArray.getJSONObject(i);

                // Folder name = "key"
                String key = obj.optString("key", "Unknown_Key");
                File dir = new File(BASE_PATH, key);
                if (!dir.exists()) dir.mkdirs();

                // File name = "index"
                String indexName = obj.optString("index", "Unknown_Index");
                String safeFileName = indexName.replaceAll("[\\\\/:*?\"<>|]", "_") + ".csv";
                File csvFile = new File(dir, safeFileName);

                boolean fileExists = csvFile.exists();

                try (PrintWriter writer = new PrintWriter(new FileWriter(csvFile, true))) {
                    // Step 4: Write header if new file
                    if (!fileExists) {
                        writer.println("\"Date\",\"key\",\"index\",\"indexSymbol\",\"last\",\"variation\",\"percentChange\",\"open\",\"high\",\"low\",\"previousClose\",\"yearHigh\",\"yearLow\",\"indicativeClose\",\"pe\",\"pb\",\"dy\",\"declines\",\"advances\",\"unchanged\",\"perChange365d\",\"perChange30d\",\"date365dAgo\",\"date30dAgo\",\"previousDay\",\"oneWeekAgo\",\"oneMonthAgoVal\",\"oneWeekAgoVal\",\"oneYearAgoVal\",\"previousDayVal\",\"chart365dPath\",\"chart30dPath\",\"chartTodayPath\"");
                    }

                    // Step 5: Write one data row
                    String date = new SimpleDateFormat("dd-MMM-yyyy").format(new Date());

                    writer.printf("\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\",\"%s\"%n",
                            date,
                            escape(obj.optString("key")),
                            escape(obj.optString("index")),
                            escape(obj.optString("indexSymbol")),
                            obj.optString("last", "0"),
                            obj.optString("variation", "0"),
                            obj.optString("percentChange", "0"),
                            obj.optString("open", "0"),
                            obj.optString("high", "0"),
                            obj.optString("low", "0"),
                            obj.optString("previousClose", "0"),
                            obj.optString("yearHigh", "0"),
                            obj.optString("yearLow", "0"),
                            obj.optString("indicativeClose", "0"),
                            obj.optString("pe", "0"),
                            obj.optString("pb", "0"),
                            obj.optString("dy", "0"),
                            escape(obj.optString("declines")),
                            escape(obj.optString("advances")),
                            escape(obj.optString("unchanged")),
                            obj.optString("perChange365d", "0"),
                            obj.optString("perChange30d", "0"),
                            escape(obj.optString("date365dAgo")),
                            escape(obj.optString("date30dAgo")),
                            escape(obj.optString("previousDay")),
                            escape(obj.optString("oneWeekAgo")),
                            obj.optString("oneMonthAgoVal", "0"),
                            obj.optString("oneWeekAgoVal", "0"),
                            obj.optString("oneYearAgoVal", "0"),
                            obj.optString("previousDayVal", "0"),
                            escape(obj.optString("chart365dPath")),
                            escape(obj.optString("chart30dPath")),
                            escape(obj.optString("chartTodayPath"))
                    );
                }

                System.out.println("✅ Data written to: " + csvFile.getAbsolutePath());
            }

            System.out.println("\n🎉 All index data saved successfully in: " + BASE_PATH);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch data from the API
    private static String fetchAPIData(String apiUrl) throws IOException {
        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("User-Agent", "Mozilla/5.0");
        conn.setRequestProperty("Accept", "application/json");
        conn.connect();

        if (conn.getResponseCode() != 200) {
            throw new IOException("Failed to fetch API data. HTTP code: " + conn.getResponseCode());
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line);
            return sb.toString();
        }
    }

    // Escape double quotes for CSV
    private static String escape(String text) {
        if (text == null) return "";
        return text.replace("\"", "\"\"");
    }
}
