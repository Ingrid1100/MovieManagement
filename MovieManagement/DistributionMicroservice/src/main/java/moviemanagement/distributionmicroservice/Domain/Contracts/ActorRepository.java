package moviemanagement.distributionmicroservice.Domain.Contracts;

import moviemanagement.distributionmicroservice.Domain.Actor;

import java.util.List;
import java.util.Map;

public interface ActorRepository {
    boolean addActor(Actor actor);
    boolean updateActor(Actor actor);
    boolean deleteActor(int idActor);
    List<Actor> getActors();
    Map<Integer, String> getActorNameMap();
}
