package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.Scenarist;
import MovieManagement.Model.Observable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScenaristViewModel extends Observable {
    private List<Scenarist> scenarists;
    private Map<Integer, String> movieNameMap;

    public ScenaristViewModel(List<Scenarist> scenarists, Map<Integer, String> movieNameMap) {
        this.scenarists = scenarists;
        this.movieNameMap = movieNameMap;
    }

    public List<Scenarist> getScenarists() {
        return scenarists;
    }

    public void setScenarists(List<Scenarist> scenarists) {
        this.scenarists = scenarists;
        notifyObservers();
    }

    public String getMovieNameById(int idFilm) {
        return movieNameMap.getOrDefault(idFilm, "Unknown Movie");
    }

    public List<Map<String, Object>> getScenaristsAsMaps() {
        List<Map<String, Object>> scenaristMaps = new ArrayList<>();
        for (Scenarist scenarist : scenarists) {
            Map<String, Object> scenaristMap = new HashMap<>();
            scenaristMap.put("idScenarist", scenarist.getIdScenarist());
            scenaristMap.put("name", scenarist.getName());
            scenaristMap.put("birthDate", scenarist.getBirthDate());
            scenaristMap.put("nationality", scenarist.getNationality());
            scenaristMap.put("image", scenarist.getImage());
            scenaristMap.put("filmList", scenarist.getFilmList());
            scenaristMaps.add(scenaristMap);
        }
        return scenaristMaps;
    }
}