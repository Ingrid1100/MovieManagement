package moviemanagement.filmmicroservice.Service;

import moviemanagement.filmmicroservice.Domain.Category;
import moviemanagement.filmmicroservice.Domain.Contracts.FilmRepository;
import moviemanagement.filmmicroservice.Domain.Film;
import moviemanagement.filmmicroservice.Domain.MovieType;

import java.util.List;
import java.util.stream.Collectors;

public class FilmService {
    FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    public boolean addFilm(Film film) {
        return filmRepository.addFilm(film);
    }

    public boolean updateFilm(Film film) {
        return filmRepository.updateFilm(film);
    }

    public boolean deleteFilm(int idFilm) {
        return filmRepository.deleteFilm(idFilm);
    }

    public List<Film> getAllFilms() {
        return filmRepository.getFilms();
    }

    public List<String> getMoviesByRegizorId(int regizorId) {
        return filmRepository.getMoviesByRegizorId(regizorId);
    }

    public List<String> getMoviesByScenaristId(int scenaristId) {
        return filmRepository.getMoviesByScenaristId(scenaristId);
    }

    public List<String> getMoviesByProducerId(int producerId) {
        return filmRepository.getMoviesByProducerId(producerId);
    }

    public List<Film> getFilteredFilms(String movieType, String category, String releaseYear) {
        List<Film> films = filmRepository.getFilms();
        return films.stream()
                .filter(film -> movieType == null || movieType.isEmpty() || MovieType.valueOf(movieType).equals(film.getMovieType()))
                .filter(film -> category == null || category.isEmpty() || Category.valueOf(category).equals(film.getCategory()))
                .filter(film -> releaseYear == null || releaseYear.isEmpty() || film.getReleaseDate().toString().startsWith(releaseYear))
                .collect(Collectors.toList());
    }

    public List<String> getAllMovieTypes() {
        return filmRepository.getAllMovieTypes();
    }

    public List<String> getAllCategories() {
        return filmRepository.getAllCategories();
    }

    public List<Film> searchFilmByTitle(String title) {
        return filmRepository.searchFilmByTitle(title);
    }
}
