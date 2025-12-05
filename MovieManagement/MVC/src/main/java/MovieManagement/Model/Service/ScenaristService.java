package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.Scenarist;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class ScenaristService {
    private String BASE_URL = "http://localhost:8082/scenarists";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<Scenarist> getAllScenarists() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Scenarist>>() {});
        }
    }

    public void addScenarist(Scenarist scenarist) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", scenarist);
    }

    public void updateScenarist(Scenarist scenarist) throws IOException {
        URL url = new URL(BASE_URL + "/update/" + scenarist.getIdScenarist());
        sendPostOrPutRequest(url, "PUT", scenarist);
    }

    public void deleteScenarist(int idScenarist) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idScenarist);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    private void sendPostOrPutRequest(URL url, String method, Scenarist scenarist) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, scenarist);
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

    public List<String> getMoviesByScenaristId(int scenaristId) throws IOException {
        String filmServiceUrl = "http://localhost:8083/films/movies/scenarist/" + scenaristId;
        HttpURLConnection connection = (HttpURLConnection) new URL(filmServiceUrl).openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/json");
        if (connection.getResponseCode() == 200) {
            try (InputStream input = connection.getInputStream()) {
                return objectMapper.readValue(input, new TypeReference<List<String>>() {});
            }
        } else {
            System.err.println("Failed to fetch movies for Scenarist ID: " + scenaristId + ". Response code: " + connection.getResponseCode());
        }
        return List.of();
    }

    public List<String> getAllScenaristNames() throws IOException {
        URL url = new URL(BASE_URL + "/all/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<String>>() {});
        }
    }
}