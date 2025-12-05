package MovieManagement.Model;

import java.util.ArrayList;
import java.util.List;

public abstract class Observable {
    protected List<Observer> observersList;

    public Observable() {
        this.observersList = new ArrayList<>();
    }

    public void add(Observer obs) {
        this.observersList.add(0, obs);
        this.notifyObservers();
    }

    public void delete(Observer obs) {
        this.observersList.remove(obs);
        this.notifyObservers();
    }

    public void notifyObservers() {
        for (Observer obs : this.observersList) {
            obs.update(this);
        }
    }

    public List<Observer> getObserversList() {
        return this.observersList;
    }

    public void setObserversList(List<Observer> observersList) {
        this.observersList = observersList;
    }
}