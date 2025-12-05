package moviemanagement.distributionmicroservice.Infrastructure;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import moviemanagement.distributionmicroservice.Domain.Scenarist;
import moviemanagement.distributionmicroservice.Domain.Contracts.ScenaristRepository;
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
public class ScenaristInfrastructure implements ScenaristRepository {
    private final String url = "jdbc:mysql://localhost:3306/DistributionMicroservice";
    private final String username = "root";
    private final String password = "idk_ceseintampla!";

    @Override
    public boolean addScenarist(Scenarist scenarist) {
        String query = "INSERT INTO Scenarist (name, birthDate, nationality, image) VALUES (?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, scenarist.getName());
            statement.setDate(2, new Date(scenarist.getBirthDate().getTime()));
            statement.setString(3, scenarist.getNationality());
            statement.setString(4, scenarist.getImage());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateScenarist(Scenarist scenarist) {
        String query = "UPDATE Scenarist SET name = ?, birthDate = ?, nationality = ?, image = ? WHERE idScenarist = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, scenarist.getName());
            statement.setDate(2, new Date(scenarist.getBirthDate().getTime()));
            statement.setString(3, scenarist.getNationality());
            statement.setString(4, scenarist.getImage());
            statement.setInt(5, scenarist.getIdScenarist());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteScenarist(int idScenarist) {
        String query = "DELETE FROM Scenarist WHERE idScenarist = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idScenarist);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Scenarist> getScenarists() {
        String query = "SELECT * FROM Scenarist";
        List<Scenarist> scenarists = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Scenarist scenarist = new Scenarist();
                scenarist.setIdScenarist(resultSet.getInt("idScenarist"));
                scenarist.setName(resultSet.getString("name"));
                scenarist.setBirthDate(resultSet.getDate("birthDate"));
                scenarist.setNationality(resultSet.getString("nationality"));
                scenarist.setImage(resultSet.getString("image"));
                scenarists.add(scenarist);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return scenarists;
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
    public Map<Integer, String> getScenaristNameMap() {
        Map<Integer, String> scenaristNameMap = new HashMap<>();
        String query = "SELECT idScenarist, name FROM Scenarist";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                scenaristNameMap.put(rs.getInt("idScenarist"), rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return scenaristNameMap;
    }

    @Override
    public List<String> getAllScenaristsName() {
        List<String> scenaristNames = new ArrayList<>();
        String query = "SELECT name FROM Scenarist";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                scenaristNames.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return scenaristNames;
    }
}