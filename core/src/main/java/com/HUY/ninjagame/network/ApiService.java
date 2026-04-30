package com.HUY.ninjagame.network;

import com.HUY.ninjagame.network.DTO.LoginTraVe;
import com.HUY.ninjagame.network.DTO.NhanVatTraVe;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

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

    public static LoginTraVe DangNhap(String username, String password) {
        try {
            URL url = new URL(BASE_URL + "/auth/login");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            String jsonInput = String.format(
                "{\"username\":\"%s\",\"password\":\"%s\"}",
                username, password
            );

            try (OutputStream outputStream = connection.getOutputStream()) {
                byte[] input = jsonInput.getBytes("utf-8");
                outputStream.write(input, 0, input.length);
            }

            int status = connection.getResponseCode();

            if (status == 200 || status == 201) {

                BufferedReader bufferedReader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
                );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = bufferedReader.readLine()) != null) {
                    response.append(line.trim());
                }
                bufferedReader.close();

                JsonObject jsonObject = JsonParser
                    .parseString(response.toString())
                    .getAsJsonObject();

                LoginTraVe loginTraVe = new LoginTraVe();

                // account info
                loginTraVe.accountId = jsonObject.get("accountId").getAsLong();
                loginTraVe.username = jsonObject.get("username").getAsString();

                // characters list
                JsonArray chars = jsonObject.has("characters") && !jsonObject.get("characters").isJsonNull()
                    ? jsonObject.getAsJsonArray("characters")
                    : new JsonArray();

                List<Long> characterIds = new java.util.ArrayList<>();

                for (int i = 0; i < chars.size(); i++) {
                    characterIds.add(chars.get(i).getAsLong());
                }

                loginTraVe.characterIds = characterIds;

                return loginTraVe;

            } else {
                System.out.println("Đăng nhập thất bại, mã lỗi " + status);

                BufferedReader errorReader = new BufferedReader(
                    new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8)
                );

                StringBuilder error = new StringBuilder();
                String line;

                while ((line = errorReader.readLine()) != null) {
                    error.append(line.trim());
                }

                errorReader.close();
                System.out.println("Error: " + error);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static List<NhanVatTraVe> LoadPreviewCharacters(List<Long> ids){
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();   // trả về list rỗng thay vì null
        }

        try {
            URL url = new URL(BASE_URL + "/player/preview-player");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setDoOutput(true);

            JsonArray arr = new JsonArray();
            for (Long id : ids) arr.add(id);

            JsonObject body = new JsonObject();
            body.add("characterIds", arr);

            try (OutputStream os = connection.getOutputStream()) {
                os.write(body.toString().getBytes("utf-8"));
            }

            BufferedReader br = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
            );

            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line.trim());

            JsonArray jsonArr = JsonParser.parseString(sb.toString()).getAsJsonArray();

            List<NhanVatTraVe> list = new ArrayList<>();

            for (int i = 0; i < jsonArr.size(); i++) {
                JsonObject o = jsonArr.get(i).getAsJsonObject();

                NhanVatTraVe nv = new NhanVatTraVe();
                nv.id = o.get("id").getAsLong();
                nv.name = o.get("name").getAsString();
                nv.level = o.get("level").getAsInt();
                nv.gioiTinh = o.get("gioiTinh").getAsString();
                nv.kieuToc = o.get("kieuToc").getAsInt();
                nv.aoId = (o.has("aoId") && !o.get("aoId").isJsonNull())
                    ? o.get("aoId").getAsString()
                    : null;

                nv.quanId = (o.has("quanId") && !o.get("quanId").isJsonNull())
                    ? o.get("quanId").getAsString()
                    : null;

                list.add(nv);
            }

            return list;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public static NhanVatTraVe LoadCharacterById(long id){
        try {
            URL url = new URL(BASE_URL + "/player/" + id);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Content-Type", "application/json");

            int status = connection.getResponseCode();
            if (status == 200) {
                BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
                );

                StringBuilder response = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null){
                    response.append(line.trim());
                }
                reader.close();

                JsonObject jsonObject = JsonParser.parseString(response.toString()).getAsJsonObject();

                NhanVatTraVe user = new NhanVatTraVe();

                user.id = jsonObject.get("id").getAsLong();
                user.level = jsonObject.get("level").getAsInt();
                user.name = jsonObject.get("name").getAsString();
                user.gioiTinh = jsonObject.get("gioiTinh").getAsString();
                user.kieuToc = jsonObject.get("kieuToc").getAsInt();

                user.x = jsonObject.get("x").getAsFloat();
                user.y = jsonObject.get("y").getAsFloat();

                user.mapId = jsonObject.get("mapId").getAsString();

                user.aoId = jsonObject.has("aoId") && !jsonObject.get("aoId").isJsonNull()
                    ? jsonObject.get("aoId").getAsString()
                    : null;

                user.quanId = jsonObject.has("quanId") && !jsonObject.get("quanId").isJsonNull()
                    ? jsonObject.get("quanId").getAsString()
                    : null;

                user.matNaId = jsonObject.has("matNaId") && !jsonObject.get("matNaId").isJsonNull()
                    ? jsonObject.get("matNaId").getAsString()
                    : null;

                user.thuCuoiId = jsonObject.has("thuCuoiId") && !jsonObject.get("thuCuoiId").isJsonNull()
                    ? jsonObject.get("thuCuoiId").getAsString()
                    : null;

                user.yen = jsonObject.get("yen").getAsInt();
                user.xu = jsonObject.get("xu").getAsInt();
                user.luong = jsonObject.get("luong").getAsInt();

                return user;
            } else {
                System.out.println("Load character thất bại, mã lỗi: " + status);
            }

        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    public static NhanVatTraVe TaoNhanVat(Long accountId, String name, String gioiTinh, int kieuToc){
        try {
            URL url = new URL(BASE_URL + "/player/create-character");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setDoOutput(true);

            String jsonInput = String.format(
                "{\"accountId\":%d,\"name\":\"%s\",\"gioiTinh\":\"%s\",\"kieuToc\":%d}",
                accountId, name, gioiTinh, kieuToc
            );

            try (OutputStream os = connection.getOutputStream()) {
                os.write(jsonInput.getBytes("utf-8"));
            }

            int status = connection.getResponseCode();

            if (status == 200 || status == 201) {

                BufferedReader br = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
                );

                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) sb.append(line.trim());

                JsonObject o = JsonParser.parseString(sb.toString()).getAsJsonObject();

                NhanVatTraVe nv = new NhanVatTraVe();
                nv.id = o.get("id").getAsLong();
                nv.name = o.get("name").getAsString();
                nv.level = o.get("level").getAsInt();
                nv.gioiTinh = o.get("gioiTinh").getAsString();
                nv.kieuToc = o.get("kieuToc").getAsInt();

                nv.aoId = o.has("aoId") && !o.get("aoId").isJsonNull()
                    ? o.get("aoId").getAsString()
                    : null;

                nv.quanId = o.has("quanId") && !o.get("quanId").isJsonNull()
                    ? o.get("quanId").getAsString()
                    : null;

                return nv;
            }

        } catch (Exception e) {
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

    public static boolean SaveGame(NhanVatTraVe nhanVatTraVe){
        try {
            Gson gson = new Gson();

            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("id", nhanVatTraVe.id);
            jsonObject.addProperty("level", nhanVatTraVe.level);
            jsonObject.addProperty("x", (int) nhanVatTraVe.x);
            jsonObject.addProperty("y", (int) nhanVatTraVe.y);
            jsonObject.addProperty("mapId", nhanVatTraVe.mapId);
            jsonObject.addProperty("aoId", nhanVatTraVe.aoId);
            jsonObject.addProperty("quanId", nhanVatTraVe.quanId);
            jsonObject.addProperty("matNaId", nhanVatTraVe.matNaId);
            jsonObject.addProperty("thuCuoiId", nhanVatTraVe.thuCuoiId);
            jsonObject.addProperty("yen", nhanVatTraVe.yen);
            jsonObject.addProperty("xu", nhanVatTraVe.xu);
            jsonObject.addProperty("luong", nhanVatTraVe.luong);

            String jsonInput = gson.toJson(jsonObject);
            URL url = new URL(BASE_URL + "/game/save-game");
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
