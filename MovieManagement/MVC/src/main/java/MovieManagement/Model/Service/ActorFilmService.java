package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.ActorFilm;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActorFilmService {
    private String BASE_URL = "http://localhost:8083/actorfilms";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<ActorFilm> getAllActorFilms() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<ActorFilm>>() {});
        }
    }

    public void addActorFilm(ActorFilm actorFilm) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", actorFilm);
    }

    public void updateActorFilm(ActorFilm actorFilm) throws Exception {
        URL url = new URL(BASE_URL + "/update/" + actorFilm.getIdActorFilm());
        sendPostOrPutRequest(url, "PUT", actorFilm);
    }

    public void deleteActorFilm(int idActorFilm) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idActorFilm);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    private void sendPostOrPutRequest(URL url, String method, ActorFilm actorFilm) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, actorFilm);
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
}
