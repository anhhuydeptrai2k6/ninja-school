package com.HUY.ninjagame.network;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ApiService {
    private static final String BASE_URL = "http://localhost:8080";
    private static final Gson gson = new Gson();

    public static boolean DangKy(String username, String password){
        try {
            URL url = new URL(BASE_URL + "/auth/register");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");

            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            String jsonInput = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);

            try (OutputStream outputStream = connection.getOutputStream()){
                byte[] input = jsonInput.getBytes("utf-8");
                outputStream.write(input, 0, input.length);
            }
            return connection.getResponseCode() == 201;
        }
        catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public static String DangNhap(String username, String password){
        try {
            URL url = new URL(BASE_URL + "/auth/login");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            String jsonInput = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);

            try (OutputStream outputStream = connection.getOutputStream()){
                byte[] input = jsonInput.getBytes("utf-8");
                outputStream.write(input, 0, input.length);
            }

            int status = connection.getResponseCode();
            if (status == 200 || status == 201){
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                StringBuilder respone = new StringBuilder();
                String line;
                while ((line = bufferedReader.readLine()) != null){
                    respone.append(line.trim());
                }
                bufferedReader.close();

                JsonObject jsonObject = JsonParser.parseString(respone.toString()).getAsJsonObject();
                String accesToken = jsonObject.get("accesToken").getAsString();

                return accesToken;
            }
            else {
                System.out.println("Đăng nhập thất bại, mã lỗi" + status);
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
