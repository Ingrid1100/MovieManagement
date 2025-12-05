package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.Film;
import MovieManagement.Model.Observable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FilmViewModel extends Observable {
    private List<Film> films;
    private Map<Integer, String> regizorNameMap;
    private Map<Integer, String> scenaristNameMap;
    private Map<Integer, String> producerNameMap;
    private Map<Integer, String> actorNameMap;

    public FilmViewModel(List<Film> films, Map<Integer, String> actorNameMap) {
        this.films = films;
        this.actorNameMap = actorNameMap;
    }

    public FilmViewModel(List<Film> films, Map<Integer, String> regizorNameMap, Map<Integer, String> scenaristNameMap,
                         Map<Integer, String> producerNameMap, Map<Integer, String> actorNameMap) {
        this.films = films;
        this.regizorNameMap = regizorNameMap;
        this.scenaristNameMap = scenaristNameMap;
        this.producerNameMap = producerNameMap;
        this.actorNameMap = actorNameMap;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
        notifyObservers();
    }

    public String getRegizorNameById(int idRegizor) {
        return regizorNameMap.getOrDefault(idRegizor, "Unknown Regizor");
    }

    public String getScenaristNameById(int idScenarist) {
        return scenaristNameMap.getOrDefault(idScenarist, "Unknown Scenarist");
    }

    public String getProducerNameById(int idProducer) {
        return producerNameMap.getOrDefault(idProducer, "Unknown Producer");
    }

    public String getActorNameById(int idActor) {
        return actorNameMap.getOrDefault(idActor, "Unknown Actor");
    }

    public List<Map<String, Object>> getFilmsAsMaps() {
        List<Map<String, Object>> filmMaps = new ArrayList<>();
        for (Film film : films) {
            Map<String, Object> filmMap = new HashMap<>();
            filmMap.put("idFilm", film.getIdFilm());
            filmMap.put("title", film.getTitle());
            filmMap.put("releaseDate", film.getReleaseDate());
            filmMap.put("movieType", film.getMovieType());
            filmMap.put("category", film.getCategory());
            filmMap.put("idRegizor", film.getIdRegizor());
            filmMap.put("idScenarist", film.getIdScenarist());
            filmMap.put("idProducer", film.getIdProducer());
            filmMap.put("actors", film.getActors());
            filmMap.put("image1", film.getImage1());
            filmMap.put("image2", film.getImage2());
            filmMap.put("image3", film.getImage3());
            filmMaps.add(filmMap);
        }
        return filmMaps;
    }
}
