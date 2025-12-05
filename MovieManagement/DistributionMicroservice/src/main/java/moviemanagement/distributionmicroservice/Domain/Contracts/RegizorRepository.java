package moviemanagement.distributionmicroservice.Domain.Contracts;

import moviemanagement.distributionmicroservice.Domain.Regizor;

import java.util.List;
import java.util.Map;

public interface RegizorRepository {
    boolean addRegizor(Regizor regizor);
    boolean updateRegizor(Regizor regizor);
    boolean deleteRegizor(int idRegizor);
    List<Regizor> getRegizors();
    Map<Integer, String> getMovieNameMap();
    Map<Integer, String> getRegizorNameMap();
    List<String> getAllRegizorsName();
}
