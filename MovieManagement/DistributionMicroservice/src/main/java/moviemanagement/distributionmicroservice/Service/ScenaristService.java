package moviemanagement.distributionmicroservice.Service;

import moviemanagement.distributionmicroservice.Domain.Contracts.ScenaristRepository;
import moviemanagement.distributionmicroservice.Domain.Scenarist;

import java.util.List;
import java.util.Map;

public class ScenaristService {
    ScenaristRepository scenaristRepository;

    public ScenaristService(ScenaristRepository scenaristRepository) {
        this.scenaristRepository = scenaristRepository;
    }

    public boolean addScenarist(Scenarist scenarist) {
        return scenaristRepository.addScenarist(scenarist);
    }

    public boolean updateScenarist(Scenarist scenarist) {
        return scenaristRepository.updateScenarist(scenarist);
    }

    public boolean deleteScenarist(int idScenarist) {
        return scenaristRepository.deleteScenarist(idScenarist);
    }

    public List<Scenarist> getAllScenarists() {
        return scenaristRepository.getScenarists();
    }

    public Map<Integer, String> getMovieNameMap() {
        return scenaristRepository.getMovieNameMap();
    }

    public Map<Integer, String> getScenaristNameMap() {
        return scenaristRepository.getScenaristNameMap();
    }

    public List<String> getAllScenaristsName() {
        return scenaristRepository.getAllScenaristsName();
    }
}
