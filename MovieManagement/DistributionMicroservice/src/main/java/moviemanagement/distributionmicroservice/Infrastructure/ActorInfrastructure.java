package moviemanagement.distributionmicroservice.Infrastructure;

import moviemanagement.distributionmicroservice.Domain.Actor;
import moviemanagement.distributionmicroservice.Domain.Contracts.ActorRepository;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ActorInfrastructure implements ActorRepository {
    private final String url = "jdbc:mysql://localhost:3306/DistributionMicroservice";
    private final String username = "root";
    private final String password = "idk_ceseintampla!";

    @Override
    public boolean addActor(Actor actor) {
        String query = "INSERT INTO Actor (name, birthDate, nationality, image) VALUES (?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, actor.getName());
            statement.setDate(2, new Date(actor.getBirthDate().getTime()));
            statement.setString(3, actor.getNationality());
            statement.setString(4, actor.getImage());
            int affectedRows = statement.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        actor.setIdActor(generatedKeys.getInt(1));
                    }
                }
            }
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateActor(Actor actor) {
        String query = "UPDATE Actor SET name = ?, birthDate = ?, nationality = ?, image = ? WHERE idActor = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, actor.getName());
            statement.setDate(2, new Date(actor.getBirthDate().getTime()));
            statement.setString(3, actor.getNationality());
            statement.setString(4, actor.getImage());
            statement.setInt(5, actor.getIdActor());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteActor(int idActor) {
        String query = "DELETE FROM Actor WHERE idActor = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idActor);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Actor> getActors() {
        String query = "SELECT * FROM Actor";
        List<Actor> actors = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Actor actor = new Actor();
                actor.setIdActor(resultSet.getInt("idActor"));
                actor.setName(resultSet.getString("name"));
                actor.setBirthDate(resultSet.getDate("birthDate"));
                actor.setNationality(resultSet.getString("nationality"));
                actor.setImage(resultSet.getString("image"));
                actors.add(actor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return actors;
    }

    @Override
    public Map<Integer, String> getActorNameMap() {
        Map<Integer, String> actorNameMap = new HashMap<>();
        String query = "SELECT idActor, name FROM Actor";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                actorNameMap.put(rs.getInt("idActor"), rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return actorNameMap;
    }
}
