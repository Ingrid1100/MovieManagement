package moviemanagement.distributionmicroservice.Service;

import moviemanagement.distributionmicroservice.Domain.Actor;
import moviemanagement.distributionmicroservice.Domain.Contracts.ActorRepository;

import java.util.List;
import java.util.Map;

public class ActorService {
    ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public boolean addActor(Actor actor) {
        return actorRepository.addActor(actor);
    }

    public boolean updateActor(Actor actor) {
        return actorRepository.updateActor(actor);
    }

    public boolean deleteActor(int idActor) {
        return actorRepository.deleteActor(idActor);
    }

    public List<Actor> getAllActors() {
        return actorRepository.getActors();
    }

    public Map<Integer, String> getActorNameMap() {
        return actorRepository.getActorNameMap();
    }
}
