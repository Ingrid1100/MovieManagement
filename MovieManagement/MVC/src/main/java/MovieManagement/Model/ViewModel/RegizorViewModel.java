package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.Regizor;
import MovieManagement.Model.Observable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegizorViewModel extends Observable {
    private List<Regizor> regizors;
    private Map<Integer, String> movieNameMap;

    public RegizorViewModel(List<Regizor> regizors, Map<Integer, String> movieNameMap) {
        this.regizors = regizors;
        this.movieNameMap = movieNameMap;
    }

    public List<Regizor> getRegizors() {
        return regizors;
    }

    public void setRegizors(List<Regizor> regizors) {
        this.regizors = regizors;
        notifyObservers();
    }

    public String getMovieNameById(int idFilm) {
        return movieNameMap.getOrDefault(idFilm, "Unknown Movie");
    }

    public List<Map<String, Object>> getRegizorsAsMaps() {
        List<Map<String, Object>> regizorMaps = new ArrayList<>();
        for (Regizor regizor : regizors) {
            Map<String, Object> regizorMap = new HashMap<>();
            regizorMap.put("idRegizor", regizor.getIdRegizor());
            regizorMap.put("name", regizor.getName());
            regizorMap.put("birthDate", regizor.getBirthDate());
            regizorMap.put("nationality", regizor.getNationality());
            regizorMap.put("image", regizor.getImage());
            regizorMap.put("filmList", regizor.getFilmList());
            regizorMaps.add(regizorMap);
        }
        return regizorMaps;
    }
}
