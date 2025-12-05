package moviemanagement.usermicroservice.Domain.Contracts;

import moviemanagement.usermicroservice.Domain.User;

import java.util.List;

public interface UserRepository {
    boolean addUser(User user);
    boolean updateUser(User user);
    boolean deleteUser(int idUser);
    List<User> getUsers();
    User getUserByEmailAndPassword(String email, String password);
    List<User> getUsersByType(String userType);
}
