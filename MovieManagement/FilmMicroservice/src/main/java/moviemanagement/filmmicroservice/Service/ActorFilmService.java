package moviemanagement.filmmicroservice.Service;

import moviemanagement.filmmicroservice.Domain.ActorFilm;
import moviemanagement.filmmicroservice.Domain.Contracts.ActorFilmRepository;

import java.util.List;
import java.util.Map;

public class ActorFilmService {
    ActorFilmRepository actorFilmRepository;

    public ActorFilmService(ActorFilmRepository actorFilmRepository) {
        this.actorFilmRepository = actorFilmRepository;
    }

    public boolean addActorFilm(ActorFilm actorFilm) {
        return actorFilmRepository.addActorFilm(actorFilm);
    }

    public boolean updateActorFilm(ActorFilm actorFilm) {
        return actorFilmRepository.updateActorFilm(actorFilm);
    }

    public boolean deleteActorFilm(int idActorFilm) {
        return actorFilmRepository.deleteActorFilm(idActorFilm);
    }

    public List<ActorFilm> getAllActorFilms() {
        return actorFilmRepository.getActorFilms();
    }

    public List<ActorFilm> getActorFilmsByName(int actorId) {
        return actorFilmRepository.getFilmsForActor(actorId);
    }

    public Map<Integer, String> getMovieNameMap() {
        return actorFilmRepository.getMovieNameMap();
    }
}
