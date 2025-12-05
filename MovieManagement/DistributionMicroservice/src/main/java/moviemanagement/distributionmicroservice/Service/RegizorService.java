package moviemanagement.distributionmicroservice.Service;

import moviemanagement.distributionmicroservice.Domain.Contracts.RegizorRepository;
import moviemanagement.distributionmicroservice.Domain.Regizor;

import java.util.List;
import java.util.Map;

public class RegizorService {
    RegizorRepository regizorRepository;

    public RegizorService(RegizorRepository regizorRepository) {
        this.regizorRepository = regizorRepository;
    }

    public boolean addRegizor(Regizor regizor) {
        return regizorRepository.addRegizor(regizor);
    }

    public boolean updateRegizor(Regizor regizor) {
        return regizorRepository.updateRegizor(regizor);
    }

    public boolean deleteRegizor(int idRegizor) {
        return regizorRepository.deleteRegizor(idRegizor);
    }

    public List<Regizor> getAllRegizors() {
        return regizorRepository.getRegizors();
    }

    public Map<Integer, String> getMovieNameMap() {
        return regizorRepository.getMovieNameMap();
    }

    public Map<Integer, String> getRegizorNameMap() {
        return regizorRepository.getRegizorNameMap();
    }

    public List<String> getAllRegizorsName() {
        return regizorRepository.getAllRegizorsName();
    }
}
