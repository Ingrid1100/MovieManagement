package moviemanagement.filmmicroservice.Domain.Contracts;

import moviemanagement.filmmicroservice.Domain.ActorFilm;

import java.util.List;
import java.util.Map;

public interface ActorFilmRepository {
    boolean addActorFilm(ActorFilm actorFilm);
    boolean updateActorFilm(ActorFilm actorFilm);
    boolean deleteActorFilm(int idActorFilm);
    List<ActorFilm> getActorFilms();
    List<ActorFilm> getFilmsForActor(int idActor);
    Map<Integer, String> getMovieNameMap();
}
