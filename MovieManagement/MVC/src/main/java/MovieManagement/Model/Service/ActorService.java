package MovieManagement.Model.Service;

import MovieManagement.Model.DTO.Actor;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class ActorService {
    private String BASE_URL = "http://localhost:8082/actors";
    private ObjectMapper objectMapper = new ObjectMapper();

    public List<Actor> getAllActors() throws IOException {
        URL url = new URL(BASE_URL + "/all");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        try (InputStream input = con.getInputStream()) {
            return objectMapper.readValue(input, new TypeReference<List<Actor>>() {});
        }
    }

    public void addActor(Actor actor) throws IOException {
        URL url = new URL(BASE_URL + "/add");
        sendPostOrPutRequest(url, "POST", actor);
    }

    public void updateActor(Actor actor) throws IOException {
        URL url = new URL(BASE_URL + "/update/" + actor.getIdActor());
        sendPostOrPutRequest(url, "PUT", actor);
    }

    public void deleteActor(int idActor) throws IOException {
        URL url = new URL(BASE_URL + "/delete/" + idActor);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("DELETE");
        con.getResponseCode();
    }

    private void sendPostOrPutRequest(URL url, String method, Actor actor) throws IOException {
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod(method);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);
        try (OutputStream os = con.getOutputStream()) {
            objectMapper.writeValue(os, actor);
        }
        con.getResponseCode();
    }
}
