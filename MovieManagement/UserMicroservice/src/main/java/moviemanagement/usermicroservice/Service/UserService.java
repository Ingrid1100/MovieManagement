package moviemanagement.usermicroservice.Service;

import moviemanagement.usermicroservice.Domain.Contracts.NotificationService;
import moviemanagement.usermicroservice.Domain.Contracts.UserRepository;
import moviemanagement.usermicroservice.Domain.User;
import moviemanagement.usermicroservice.Infrastructure.EmailService;
import org.springframework.http.ResponseEntity;

import java.util.List;

public class UserService {
    private UserRepository userRepository;
    private final EmailService emailService;
    private final NotificationService notificationService;

    public UserService(UserRepository userRepository, EmailService emailService, NotificationService notificationService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.notificationService = notificationService;
    }

    public boolean addUser(User user) {
        boolean success = userRepository.addUser(user);
        if (success) {
            String message = "Account created for: " + user.getName();
            emailService.sendSimpleEmail(user.getEmail(), "Welcome to MovieManagement", message);
            notificationService.sendSmsNotification(user, message);
        }
        return success;
    }

    public boolean updateUser(User user) {
        boolean success = userRepository.updateUser(user);
        if (success) {
            String message = "Account updated for: " + user.getName();
            emailService.sendSimpleEmail(user.getEmail(), "Account Updated", message);
            notificationService.sendSmsNotification(user, message);
        }
        return success;
    }

    public boolean deleteUser(int idUser) {
        return userRepository.deleteUser(idUser);
    }

    public List<User> getUsers() {
        return userRepository.getUsers();
    }

    public User login(String email, String password) {
        return userRepository.getUserByEmailAndPassword(email, password);
    }

    public ResponseEntity<String> exportToCSV() {
        List<User> users = getUsers();
        StringBuilder csv = new StringBuilder();
        csv.append("idUser,name,email,phoneNumber,password,userType\n");
        for (User user : users) {
            csv.append(user.getIdUser()).append(",")
                    .append(user.getName()).append(",")
                    .append(user.getEmail()).append(",")
                    .append(user.getPhoneNumber()).append(",")
                    .append(user.getPassword()).append(",")
                    .append(user.getUserType()).append("\n");
        }
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=users.csv")
                .body(csv.toString());
    }

    public List<User> filterByUserType(String userType) {
        return userRepository.getUsersByType(userType);
    }
}
