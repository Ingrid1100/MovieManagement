package moviemanagement.distributionmicroservice.Infrastructure;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import moviemanagement.distributionmicroservice.Domain.Regizor;
import moviemanagement.distributionmicroservice.Domain.Contracts.RegizorRepository;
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
public class RegizorInfrastructure implements RegizorRepository {
    private final String url = "jdbc:mysql://localhost:3306/DistributionMicroservice";
    private final String username = "root";
    private final String password = "idk_ceseintampla!";

    @Override
    public boolean addRegizor(Regizor regizor) {
        String query = "INSERT INTO Regizor (name, birthDate, nationality, image) VALUES (?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, regizor.getName());
            statement.setDate(2, new Date(regizor.getBirthDate().getTime()));
            statement.setString(3, regizor.getNationality());
            statement.setString(4, regizor.getImage());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateRegizor(Regizor regizor) {
        String query = "UPDATE Regizor SET name = ?, birthDate = ?, nationality = ?, image = ? WHERE idRegizor = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, regizor.getName());
            statement.setDate(2, new Date(regizor.getBirthDate().getTime()));
            statement.setString(3, regizor.getNationality());
            statement.setString(4, regizor.getImage());
            statement.setInt(5, regizor.getIdRegizor());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteRegizor(int idRegizor) {
        String query = "DELETE FROM Regizor WHERE idRegizor = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idRegizor);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Regizor> getRegizors() {
        String query = "SELECT * FROM Regizor";
        List<Regizor> regizors = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Regizor regizor = new Regizor();
                regizor.setIdRegizor(resultSet.getInt("idRegizor"));
                regizor.setName(resultSet.getString("name"));
                regizor.setBirthDate(resultSet.getDate("birthDate"));
                regizor.setNationality(resultSet.getString("nationality"));
                regizor.setImage(resultSet.getString("image"));
                regizors.add(regizor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return regizors;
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
    public Map<Integer, String> getRegizorNameMap() {
        Map<Integer, String> regizorNameMap = new HashMap<>();
        String query = "SELECT idRegizor, name FROM Regizor";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                regizorNameMap.put(rs.getInt("idRegizor"), rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return regizorNameMap;
    }

    @Override
    public List<String> getAllRegizorsName() {
        List<String> regizorNames = new ArrayList<>();
        String query = "SELECT name FROM Regizor";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                regizorNames.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return regizorNames;
    }
}