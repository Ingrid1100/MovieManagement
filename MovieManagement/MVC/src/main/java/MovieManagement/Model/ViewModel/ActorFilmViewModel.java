package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.ActorFilm;
import MovieManagement.Model.Observable;

import java.util.List;

public class ActorFilmViewModel extends Observable {
    private List<ActorFilm> actorFilms;

    public ActorFilmViewModel(List<ActorFilm> actorFilms) {
        this.actorFilms = actorFilms;
    }

    public List<ActorFilm> getActorFilms() {
        return actorFilms;
    }

    public void setActorFilms(List<ActorFilm> actorFilms) {
        this.actorFilms = actorFilms;
        notifyObservers();
    }
}
