package MovieManagement.Model.ViewModel;

import MovieManagement.Model.DTO.User;
import MovieManagement.Model.Observable;

import java.util.List;

public class UserViewModel extends Observable {
    private List<User> users;

    public UserViewModel(List<User> users) {
        this.users = users;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
        notifyObservers();
    }
}
