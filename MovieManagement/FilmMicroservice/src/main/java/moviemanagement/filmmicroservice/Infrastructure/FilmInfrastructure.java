package moviemanagement.filmmicroservice.Infrastructure;

import moviemanagement.filmmicroservice.Domain.Category;
import moviemanagement.filmmicroservice.Domain.Contracts.FilmRepository;
import moviemanagement.filmmicroservice.Domain.Film;
import moviemanagement.filmmicroservice.Domain.MovieType;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class FilmInfrastructure implements FilmRepository {
    private final String url = "jdbc:mysql://localhost:3306/FilmMicroservice";
    private final String username = "root";
    private final String password = "idk_ceseintampla!";

    @Override
    public boolean addFilm(Film film) {
        String query = "INSERT INTO Film (title, releaseDate, movieType, category, idRegizor, idScenarist, idProducer, " +
                "image1, image2, image3) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, film.getTitle());
            statement.setDate(2, new Date(film.getReleaseDate().getTime()));
            statement.setString(3, film.getMovieType().name());
            statement.setString(4, film.getCategory().name());
            statement.setInt(5, film.getIdRegizor());
            statement.setInt(6, film.getIdScenarist());
            statement.setInt(7, film.getIdProducer());
            statement.setString(8, film.getImage1());
            statement.setString(9, film.getImage2());
            statement.setString(10, film.getImage3());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateFilm(Film film) {
        String query = "UPDATE Film SET title = ?, releaseDate = ?, movieType = ?, category = ?, idRegizor = ?, idScenarist = ?, idProducer = ?, image1 = ?, image2 = ?, image3 = ? WHERE idFilm = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, film.getTitle());
            statement.setDate(2, new Date(film.getReleaseDate().getTime()));
            statement.setString(3, film.getMovieType().name());
            statement.setString(4, film.getCategory().name());
            statement.setInt(5, film.getIdRegizor());
            statement.setInt(6, film.getIdScenarist());
            statement.setInt(7, film.getIdProducer());
            statement.setString(8, film.getImage1());
            statement.setString(9, film.getImage2());
            statement.setString(10, film.getImage3());
            statement.setInt(11, film.getIdFilm());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteFilm(int idFilm) {
        String query = "DELETE FROM Film WHERE idFilm = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idFilm);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Film> getFilms() {
        String query = "SELECT * FROM Film";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            List<Film> films = new ArrayList<>();
            while (resultSet.next()) {
                Film film = new Film();
                film.setIdFilm(resultSet.getInt("idFilm"));
                film.setTitle(resultSet.getString("title"));
                film.setReleaseDate(resultSet.getDate("releaseDate"));
                film.setMovieType(MovieType.valueOf(resultSet.getString("movieType")));
                film.setCategory(Category.valueOf(resultSet.getString("category")));
                film.setIdRegizor(resultSet.getInt("idRegizor"));
                film.setIdScenarist(resultSet.getInt("idScenarist"));
                film.setIdProducer(resultSet.getInt("idProducer"));
                film.setImage1(resultSet.getString("image1"));
                film.setImage2(resultSet.getString("image2"));
                film.setImage3(resultSet.getString("image3"));
                films.add(film);
            }
            return films;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<String> getMoviesByRegizorId(int regizorId) {
        List<String> movies = new ArrayList<>();
        String query = "SELECT title FROM Film WHERE idRegizor = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, regizorId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    movies.add(rs.getString("title"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movies;
    }

    @Override
    public List<String> getMoviesByScenaristId(int scenaristId) {
        List<String> movies = new ArrayList<>();
        String query = "SELECT title FROM Film WHERE idScenarist = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, scenaristId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    movies.add(rs.getString("title"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movies;
    }

    @Override
    public List<String> getMoviesByProducerId(int producerId) {
        List<String> movies = new ArrayList<>();
        String query = "SELECT title FROM Film WHERE idProducer = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, producerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    movies.add(rs.getString("title"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movies;
    }

    @Override
    public List<Film> getFilteredFilms(String type, String category, String releaseYear) {
        List<Film> films = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT * FROM Film WHERE 1=1");
        if (type != null && !type.isEmpty()) {
            query.append(" AND movieType = '").append(type).append("'");
        }
        if (category != null && !category.isEmpty()) {
            query.append(" AND category = '").append(category).append("'");
        }
        if (releaseYear != null && !releaseYear.isEmpty()) {
            query.append(" AND YEAR(releaseDate) = ").append(releaseYear);
        }
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query.toString());
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Film film = new Film();
                film.setIdFilm(rs.getInt("idFilm"));
                film.setTitle(rs.getString("title"));
                film.setReleaseDate(rs.getDate("releaseDate"));
                film.setMovieType(MovieType.valueOf(rs.getString("movieType")));
                film.setCategory(Category.valueOf(rs.getString("category")));
                film.setImage1(rs.getString("image1"));
                film.setImage2(rs.getString("image2"));
                film.setImage3(rs.getString("image3"));
                films.add(film);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return films;
    }

    @Override
    public List<String> getAllMovieTypes() {
        List<String> movieTypes = new ArrayList<>();
        String query = "SELECT DISTINCT movieType FROM Film";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                movieTypes.add(rs.getString("movieType"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movieTypes;
    }

    @Override
    public List<String> getAllCategories() {
        List<String> categories = new ArrayList<>();
        String query = "SELECT DISTINCT category FROM Film";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                categories.add(rs.getString("category"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

    @Override
    public List<Film> searchFilmByTitle(String filmTitle) {
        List<Film> films = new ArrayList<>();
        String query = "SELECT * FROM Film WHERE title = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, filmTitle);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Film film = new Film();
                    film.setIdFilm(resultSet.getInt("idFilm"));
                    film.setTitle(resultSet.getString("title"));
                    film.setReleaseDate(resultSet.getDate("releaseDate"));
                    film.setMovieType(MovieType.valueOf(resultSet.getString("movieType")));
                    film.setCategory(Category.valueOf(resultSet.getString("category")));
                    film.setIdRegizor(resultSet.getInt("idRegizor"));
                    film.setIdScenarist(resultSet.getInt("idScenarist"));
                    film.setIdProducer(resultSet.getInt("idProducer"));
                    film.setImage1(resultSet.getString("image1"));
                    film.setImage2(resultSet.getString("image2"));
                    film.setImage3(resultSet.getString("image3"));
                    films.add(film);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return films;
    }
}
