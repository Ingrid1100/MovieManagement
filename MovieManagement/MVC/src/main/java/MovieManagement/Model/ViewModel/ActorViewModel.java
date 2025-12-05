package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.Actor;
import MovieManagement.Model.Observable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActorViewModel extends Observable {
    private List<Actor> actors;
    private Map<Integer, String> movieNameMap;

    public ActorViewModel(List<Actor> actors, Map<Integer, String> movieNameMap) {
        this.actors = actors;
        this.movieNameMap = movieNameMap;
    }

    public List<Actor> getActors() {
        return actors;
    }

    public void setActors(List<Actor> actors) {
        this.actors = actors;
        notifyObservers();
    }

    public String getMovieNameById(int idFilm) {
        return movieNameMap.getOrDefault(idFilm, "Unknown Movie");
    }

    public List<Map<String, Object>> getActorsAsMaps() {
        List<Map<String, Object>> actorMaps = new ArrayList<>();
        for (Actor actor : actors) {
            Map<String, Object> actorMap = new HashMap<>();
            actorMap.put("idActor", actor.getIdActor());
            actorMap.put("name", actor.getName());
            actorMap.put("birthDate", actor.getBirthDate());
            actorMap.put("nationality", actor.getNationality());
            actorMap.put("image", actor.getImage());
            actorMap.put("actorFilmList", actor.getActorFilmList());
            actorMaps.add(actorMap);
        }
        return actorMaps;
    }
}
