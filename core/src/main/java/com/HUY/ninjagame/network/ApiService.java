package com.HUY.ninjagame.network;

import com.HUY.ninjagame.network.DTO.UserTraVe;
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

    public static UserTraVe DangNhap(String username, String password){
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

                UserTraVe userTraVe = new UserTraVe();
                JsonObject jsonObject = JsonParser.parseString(respone.toString()).getAsJsonObject();

                Long id = jsonObject.get("id").getAsLong();
                userTraVe.id = id;

                int level = jsonObject.get("level").getAsInt();
                userTraVe.level = level;

                String userName = jsonObject.get("username").getAsString();
                userTraVe.username = userName;

                float x = jsonObject.get("x").getAsFloat();
                userTraVe.x = x;

                float y = jsonObject.get("y").getAsFloat();
                userTraVe.y = y;

                String mapId = jsonObject.get("mapId").getAsString();
                userTraVe.mapId = mapId;

                String aoId = null;
                if (jsonObject.has("aoId") && !jsonObject.get("aoId").isJsonNull()) {
                    aoId = jsonObject.get("aoId").getAsString();
                }
                userTraVe.aoId = aoId;

                String quanId = null;
                if (jsonObject.has("quanId") && !jsonObject.get("quanId").isJsonNull()) {
                    quanId = jsonObject.get("quanId").getAsString();
                }
                userTraVe.quanId = quanId;

                String thuCuoiId = null;
                if (jsonObject.has("thuCuoiId") && !jsonObject.get("thuCuoiId").isJsonNull()) {
                    thuCuoiId = jsonObject.get("thuCuoiId").getAsString();
                }
                userTraVe.thuCuoiId = thuCuoiId;

                int yen = jsonObject.get("yen").getAsInt();
                userTraVe.yen = yen;

                int xu = jsonObject.get("xu").getAsInt();
                userTraVe.xu = xu;

                int luong = jsonObject.get("luong").getAsInt();
                userTraVe.luong = luong;

                return userTraVe;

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

    public static boolean DoiMatKhau(String username, String oldPassword, String newPassword){
        try {
            URL url = new URL(BASE_URL + "/auth/change-password");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("PUT");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            String jsonInput = String.format("{\"username\":\"%s\",\"oldPassword\":\"%s\",\"newPassword\":\"%s\"}", username, oldPassword, newPassword);

            try (OutputStream outputStream = connection.getOutputStream()){
                byte[] input = jsonInput.getBytes("utf-8");
                outputStream.write(input, 0, input.length);
            }
            return connection.getResponseCode() == 200;
        }
        catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    public static boolean SaveGame(UserTraVe userTraVe){
        try {
            Gson gson = new Gson();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("id", userTraVe.id);
            jsonObject.addProperty("level", userTraVe.level);
            jsonObject.addProperty("x", (int) userTraVe.x);
            jsonObject.addProperty("y", (int) userTraVe.y);
            jsonObject.addProperty("mapId", userTraVe.mapId);
            jsonObject.addProperty("aoId", userTraVe.aoId);
            jsonObject.addProperty("quanId", userTraVe.quanId);
            jsonObject.addProperty("thuCuoiId", userTraVe.thuCuoiId);
            jsonObject.addProperty("yen", userTraVe.yen);
            jsonObject.addProperty("xu", userTraVe.xu);
            jsonObject.addProperty("luong", userTraVe.luong);

            String jsonInput = gson.toJson(jsonObject);
            URL url = new URL(BASE_URL + "/auth/save-game");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("PUT");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            try (OutputStream outputStream = connection.getOutputStream()){
                outputStream.write(jsonInput.getBytes(StandardCharsets.UTF_8));
            }

            int code = connection.getResponseCode();

            if (code == 200 || code == 201){
                return true;
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
