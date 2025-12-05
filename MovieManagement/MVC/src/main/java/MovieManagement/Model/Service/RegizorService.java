package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.Regizor;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class RegizorService {
    private String BASE_URL = "http://localhost:8082/regizors";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<Regizor> getAllRegizors() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Regizor>>() {});
        }
    }

    public void addRegizor(Regizor regizor) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", regizor);
    }

    public void updateRegizor(Regizor regizor) throws IOException {
        URL url = new URL(BASE_URL + "/update/" + regizor.getIdRegizor());
        sendPostOrPutRequest(url, "PUT", regizor);
    }

    public void deleteRegizor(int idRegizor) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idRegizor);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    private void sendPostOrPutRequest(URL url, String method, Regizor regizor) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, regizor);
        }
        con.getResponseCode();
    }

    public Map<Integer, String> getMovieNameMap() throws IOException {
        URL url = new URL(BASE_URL + "/movies/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<Map<Integer, String>>() {});
        }
    }

    public List<String> getMoviesByRegizorId(int regizorId) throws IOException {
        String filmServiceUrl = "http://localhost:8083/films/movies/" + regizorId;
        HttpURLConnection connection = (HttpURLConnection) new URL(filmServiceUrl).openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/json");
        if (connection.getResponseCode() == 200) {
            try (InputStream input = connection.getInputStream()) {
                return objectMapper.readValue(input, new TypeReference<List<String>>() {});
            }
        } else {
            System.err.println("Failed to fetch movies for Regizor ID: " + regizorId + ". Response code: " + connection.getResponseCode());
        }
        return List.of();
    }

    public List<String> getAllRegizorNames() throws IOException {
        URL url = new URL(BASE_URL + "/all/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<String>>() {});
        }
    }
}
