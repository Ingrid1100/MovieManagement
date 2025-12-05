package moviemanagement.distributionmicroservice.Domain.Contracts;

import moviemanagement.distributionmicroservice.Domain.Scenarist;

import java.util.List;
import java.util.Map;

public interface ScenaristRepository {
    boolean addScenarist(Scenarist scenarist);
    boolean updateScenarist(Scenarist scenarist);
    boolean deleteScenarist(int idScenarist);
    List<Scenarist> getScenarists();
    Map<Integer, String> getMovieNameMap();
    Map<Integer, String> getScenaristNameMap();
    List<String> getAllScenaristsName();
}
