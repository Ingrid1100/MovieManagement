package moviemanagement.filmmicroservice.Domain.Contracts;

import moviemanagement.filmmicroservice.Domain.Film;

import java.util.List;

public interface FilmRepository {
    boolean addFilm(Film film);
    boolean updateFilm(Film film);
    boolean deleteFilm(int idFilm);
    List<Film> getFilms();
    List<String> getMoviesByRegizorId(int regizorId);
    List<String> getMoviesByScenaristId(int scenaristId);
    List<String> getMoviesByProducerId(int producerId);
    List<Film> getFilteredFilms(String type, String category, String releaseYear);
    List<String> getAllMovieTypes();
    List<String> getAllCategories();
    List<Film> searchFilmByTitle(String filmTitle);
}
