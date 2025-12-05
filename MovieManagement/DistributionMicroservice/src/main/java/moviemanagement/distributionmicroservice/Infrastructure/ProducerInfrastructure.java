package moviemanagement.distributionmicroservice.Infrastructure;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import moviemanagement.distributionmicroservice.Domain.Contracts.ProducerRepository;
import moviemanagement.distributionmicroservice.Domain.Producer;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ProducerInfrastructure implements ProducerRepository {
    private final String url = "jdbc:mysql://localhost:3306/DistributionMicroservice";
    private final String username = "root";
    private final String password = "idk_ceseintampla!";

    @Override
    public boolean addProducer(Producer producer) {
        String query = "INSERT INTO Producer (name, email) VALUES (?, ?)";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, producer.getName());
            statement.setString(2, producer.getEmail());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateProducer(Producer producer) {
        String query = "UPDATE Producer SET name = ?, email = ? WHERE idProducer = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, producer.getName());
            statement.setString(2, producer.getEmail());
            statement.setInt(3, producer.getIdProducer());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteProducer(int idProducer) {
        String query = "DELETE FROM Producer WHERE idProducer = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idProducer);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Producer> getProducers() {
        String query = "SELECT * FROM Producer";
        List<Producer> producers = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Producer producer = new Producer();
                producer.setIdProducer(resultSet.getInt("idProducer"));
                producer.setName(resultSet.getString("name"));
                producer.setEmail(resultSet.getString("email"));
                producers.add(producer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return producers;
    }

    @Override
    public Map<Integer, String> getMovieNameMap() {
        Map<Integer, String> movieNameMap = new HashMap<>();
        String filmServiceUrl = "http://localhost:8083/films/all";
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(filmServiceUrl).openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");

            if (connection.getResponseCode() == 200) {
                try (InputStream input = connection.getInputStream()) {
                    ObjectMapper objectMapper = new ObjectMapper();
                    List<Map<String, Object>> films = objectMapper.readValue(input, new TypeReference<>() {});
                    for (Map<String, Object> film : films) {
                        movieNameMap.put((Integer) film.get("idFilm"), (String) film.get("title"));
                    }
                }
            } else {
                System.err.println("Failed to fetch movies from FilmMicroservice. Response code: " + connection.getResponseCode());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return movieNameMap;
    }

    @Override
    public Map<Integer, String> getProducerNameMap() {
        Map<Integer, String> producerNameMap = new HashMap<>();
        String query = "SELECT idProducer, name FROM Producer";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                producerNameMap.put(rs.getInt("idProducer"), rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return producerNameMap;
    }

    @Override
    public List<String> getAllProducersName() {
        List<String> producersName = new ArrayList<>();
        String query = "SELECT name FROM Producer";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                producersName.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return producersName;
    }
}
