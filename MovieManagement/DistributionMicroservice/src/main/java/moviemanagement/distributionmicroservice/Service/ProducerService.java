package moviemanagement.distributionmicroservice.Service;

import moviemanagement.distributionmicroservice.Domain.Contracts.ProducerRepository;
import moviemanagement.distributionmicroservice.Domain.Producer;

import java.util.List;
import java.util.Map;

public class ProducerService {
    ProducerRepository producerRepository;

    public ProducerService(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }

    public boolean addProducer(Producer producer) {
        return producerRepository.addProducer(producer);
    }

    public boolean updateProducer(Producer producer) {
        return producerRepository.updateProducer(producer);
    }

    public boolean deleteProducer(int idProducer) {
        return producerRepository.deleteProducer(idProducer);
    }

    public List<Producer> getAllProducers() {
        return producerRepository.getProducers();
    }

    public Map<Integer, String> getMovieNameMap() {
        return producerRepository.getMovieNameMap();
    }

    public Map<Integer, String> getProducerNameMap() {
        return producerRepository.getProducerNameMap();
    }

    public List<String> getAllProducersName() {
        return producerRepository.getAllProducersName();
    }
}
