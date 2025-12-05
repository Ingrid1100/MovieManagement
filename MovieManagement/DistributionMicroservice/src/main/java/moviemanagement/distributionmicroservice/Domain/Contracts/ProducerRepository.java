package moviemanagement.distributionmicroservice.Domain.Contracts;

import moviemanagement.distributionmicroservice.Domain.Producer;

import java.util.List;
import java.util.Map;

public interface ProducerRepository {
    boolean addProducer(Producer producer);
    boolean updateProducer(Producer producer);
    boolean deleteProducer(int idProducer);
    List<Producer> getProducers();
    Map<Integer, String> getMovieNameMap();
    Map<Integer, String> getProducerNameMap();
    List<String> getAllProducersName();
}
