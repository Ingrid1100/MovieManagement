package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.Film;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;

public class FilmService {
    private String BASE_URL = "http://localhost:8083/films";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<Film> getAllFilms() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Film>>() {});
        }
    }

    public void addFilm(Film film) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", film);
    }

    public void updateFilm(Film film) throws IOException {
        URL url = new URL(BASE_URL + "/update/" + film.getIdFilm());
        sendPostOrPutRequest(url, "PUT", film);
    }

    public void deleteFilm(int idFilm) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idFilm);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    public List<Film> getMoviesByRegizorId(int id) throws IOException {
        URL url = new URL(BASE_URL + "/movies/" + id);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Film>>() {});
        }
    }

    public List<Film> getMoviesByScenaristId(int id) throws IOException {
        URL url = new URL(BASE_URL + "/movies/scenarist/" + id);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Film>>() {});
        }
    }

    public List<Film> getMoviesByProducerId(int id) throws IOException {
        URL url = new URL(BASE_URL + "/movies/producer/" + id);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Film>>() {});
        }
    }

    public List<Film> getFilteredFilms(String type, String category, String releaseYear) throws IOException {
        StringBuilder urlBuilder = new StringBuilder(BASE_URL + "/filter?");
        if (type != null && !type.isEmpty()) {
            urlBuilder.append("type=").append(URLEncoder.encode(type, "UTF-8")).append("&");
        }
        if (category != null && !category.isEmpty()) {
            urlBuilder.append("category=").append(URLEncoder.encode(category, "UTF-8")).append("&");
        }
        if (releaseYear != null && !releaseYear.isEmpty()) {
            urlBuilder.append("releaseYear=").append(URLEncoder.encode(releaseYear, "UTF-8")).append("&");
        }
        String url = urlBuilder.toString();
        if (url.endsWith("&") || url.endsWith("?")) {
            url = url.substring(0, url.length() - 1);
        }

        HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Film>>() {});
        }
    }

    private void sendPostOrPutRequest(URL url, String method, Film film) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, film);
        }
        con.getResponseCode();
    }

    public Map<Integer, String> getActorNameMap() throws IOException {
        URL url = new URL("http://localhost:8082/actors/actors/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<Map<Integer, String>>() {});
        }
    }

    public Map<Integer, String> getRegizorNameMap() throws IOException {
        URL url = new URL("http://localhost:8082/regizors/regizors/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<Map<Integer, String>>() {});
        }
    }

    public Map<Integer, String> getScenaristNameMap() throws IOException {
        URL url = new URL("http://localhost:8082/scenarists/scenarists/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<Map<Integer, String>>() {});
        }
    }

    public Map<Integer, String> getProducerNameMap() throws IOException {
        URL url = new URL("http://localhost:8082/producers/producers/names");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<Map<Integer, String>>() {});
        }
    }

    public List<String> getAllCategories() throws IOException {
        URL url = new URL(BASE_URL + "/categories");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<String>>() {});
        }
    }

    public List<String> getAllMovieTypes() throws IOException {
        URL url = new URL(BASE_URL + "/types");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<String>>() {});
        }
    }

    public List<Film> searchFilmByTitle(String filmTitle) throws IOException {
        URL url = new URL(BASE_URL + "/search?title=" + URLEncoder.encode(filmTitle, "UTF-8"));
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Film>>() {});
        }
    }
}
