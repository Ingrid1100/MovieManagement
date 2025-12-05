package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.User;
import MovieManagement.Model.DTO.UserType;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class UserService {
    private String BASE_URL = "http://localhost:8081/users";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<User> getAllUsers() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<User>>() {});
        }
    }

    public void addUser(User user) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", user);
    }

    public void updateUser(User user) throws IOException {
        URL url = new URL(BASE_URL + "/update/" + user.getIdUser());
        sendPostOrPutRequest(url, "PUT", user);
    }

    public void deleteUser(int idUser) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idUser);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    public void exportToCSV() throws IOException {
        URL url = new URL(BASE_URL + "/export");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream();
             FileOutputStream fos = new FileOutputStream("users.csv")) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }
        }
    }

    public List<User> filterUsersByType(UserType userType) throws IOException {
        URL url = new URL(BASE_URL + "/filter?type=" + userType.name());
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<User>>() {});
        }
    }

    public User login(String email, String password) throws IOException {
        URL url = new URL(BASE_URL + "/login");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        User userPayload = new User();
        userPayload.setEmail(email);
        userPayload.setPassword(password);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, userPayload);
        }
        int responseCode = con.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            try (InputStream input = con.getInputStream()) {
                return objectMapper.readValue(input, User.class);
            }
        } else if (responseCode == HttpURLConnection.HTTP_UNAUTHORIZED) {
            return null;
        } else {
            throw new IOException("Unexpected response code: " + responseCode);
        }
    }

    private void sendPostOrPutRequest(URL url, String method, User user) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, user);
        }
        con.getResponseCode();
    }
}
