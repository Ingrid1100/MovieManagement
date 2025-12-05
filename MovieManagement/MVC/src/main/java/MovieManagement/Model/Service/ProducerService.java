package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.Producer;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class ProducerService {
    private String BASE_URL = "http://localhost:8082/producers";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<Producer> getAllProducers() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Producer>>() {});
        }
    }

    public void addProducer(Producer producer) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", producer);
    }

    public void updateProducer(Producer producer) throws IOException {
        URL url = new URL(BASE_URL + "/update/" + producer.getIdProducer());
        sendPostOrPutRequest(url, "PUT", producer);
    }

    public void deleteProducer(int idProducer) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idProducer);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    private void sendPostOrPutRequest(URL url, String method, Producer producer) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, producer);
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

    public List<String> getMoviesByProducerId(int producerId) throws IOException {
        String filmServiceUrl = "http://localhost:8083/films/movies/producer/" + producerId;
        HttpURLConnection connection = (HttpURLConnection) new URL(filmServiceUrl).openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Accept", "application/json");
        if (connection.getResponseCode() == 200) {
            try (InputStream input = connection.getInputStream()) {
                return objectMapper.readValue(input, new TypeReference<List<String>>() {});
            }
        } else {
            System.err.println("Failed to fetch movies for Producer ID: " + producerId + ". Response code: " + connection.getResponseCode());
        }
        return List.of();
    }

    public List<String> getAllProducerNames() throws IOException {
        URL url = new URL(BASE_URL + "/all/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<String>>() {});
        }
    }
}
