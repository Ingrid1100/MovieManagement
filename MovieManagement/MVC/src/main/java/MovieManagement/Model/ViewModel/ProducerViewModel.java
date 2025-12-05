package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.Producer;
import MovieManagement.Model.Observable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProducerViewModel extends Observable {
    private List<Producer> producers;
    private Map<Integer, String> movieNameMap;

    public ProducerViewModel(List<Producer> producers, Map<Integer, String> movieNameMap) {
        this.producers = producers;
        this.movieNameMap = movieNameMap;
    }

    public List<Producer> getProducers() {
        return producers;
    }

    public void setProducers(List<Producer> producers) {
        this.producers = producers;
        notifyObservers();
    }

    public String getMovieNameById(int idFilm) {
        return movieNameMap.getOrDefault(idFilm, "Unknown Movie");
    }

    public List<Map<String, Object>> getProducersAsMaps() {
        List<Map<String, Object>> producerMaps = new ArrayList<>();
        for (Producer producer : producers) {
            Map<String, Object> producerMap = new HashMap<>();
            producerMap.put("idProducer", producer.getIdProducer());
            producerMap.put("name", producer.getName());
            producerMap.put("email", producer.getEmail());
            producerMap.put("filmList", producer.getFilmList());
            producerMaps.add(producerMap);
        }
        return producerMaps;
    }
}
