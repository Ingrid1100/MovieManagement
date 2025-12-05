package moviemanagement.filmmicroservice.Infrastructure;

import moviemanagement.filmmicroservice.Domain.ActorFilm;
import moviemanagement.filmmicroservice.Domain.Contracts.ActorFilmRepository;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ActorFilmInfrastructure implements ActorFilmRepository {
    private final String url = "jdbc:mysql://localhost:3306/FilmMicroservice";
    private final String username = "root";
    private final String password = "idk_ceseintampla!";

    @Override
    public boolean addActorFilm(ActorFilm actorFilm) {
        String query = "INSERT INTO ActorFilm (idActor, idFilm, role) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, actorFilm.getIdActor());
            stmt.setInt(2, actorFilm.getIdFilm());
            stmt.setString(3, actorFilm.getRole());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateActorFilm(ActorFilm actorFilm) {
        String query = "UPDATE ActorFilm SET idActor = ?, idFilm = ?, role = ? WHERE idActorFilm = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, actorFilm.getIdActor());
            stmt.setInt(2, actorFilm.getIdFilm());
            stmt.setString(3, actorFilm.getRole());
            stmt.setInt(4, actorFilm.getIdActorFilm());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteActorFilm(int idActorFilm) {
        String query = "DELETE FROM ActorFilm WHERE idActorFilm = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idActorFilm);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<ActorFilm> getActorFilms() {
        List<ActorFilm> list = new ArrayList<>();
        String query = "SELECT * FROM ActorFilm";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                ActorFilm af = new ActorFilm();
                af.setIdActorFilm(rs.getInt("idActorFilm"));
                af.setIdActor(rs.getInt("idActor"));
                af.setIdFilm(rs.getInt("idFilm"));
                af.setRole(rs.getString("role"));
                list.add(af);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ActorFilm> getFilmsForActor(int idActor) {
        List<ActorFilm> list = new ArrayList<>();
        String query = "SELECT * FROM ActorFilm WHERE idActor = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idActor);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ActorFilm af = new ActorFilm();
                    af.setIdActorFilm(rs.getInt("idActorFilm"));
                    af.setIdActor(rs.getInt("idActor"));
                    af.setIdFilm(rs.getInt("idFilm"));
                    af.setRole(rs.getString("role"));
                    list.add(af);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Map<Integer, String> getMovieNameMap() {
        Map<Integer, String> movieNameMap = new HashMap<>();
        String query = "SELECT idFilm, title FROM Film";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                movieNameMap.put(rs.getInt("idFilm"), rs.getString("title"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movieNameMap;
    }
}
