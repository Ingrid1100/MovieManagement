package moviemanagement.usermicroservice.Controllers;

import jakarta.mail.MessagingException;
import moviemanagement.usermicroservice.Domain.Contracts.NotificationService;
import moviemanagement.usermicroservice.Domain.DTO.LoginRequest;
import moviemanagement.usermicroservice.Domain.User;
import moviemanagement.usermicroservice.Infrastructure.EmailService;
import moviemanagement.usermicroservice.Infrastructure.UserInfrastructure;
import moviemanagement.usermicroservice.Service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserInfrastructure userInfrastructure, EmailService emailService, NotificationService notificationService) {
        this.userService = new UserService(userInfrastructure, emailService, notificationService);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addUser(@RequestBody User user) throws MessagingException {
        if (userService.addUser(user)) {
            return ResponseEntity.ok("User added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to add user");
        }
    }

    @PutMapping("/update/{id}")
    public boolean updateUser(@RequestBody User user, @PathVariable String id) {
        return userService.updateUser(user);
    }

    @DeleteMapping("delete/{id}")
    public boolean deleteUser(@PathVariable int id) {
        return userService.deleteUser(id);
    }

    @GetMapping("/all")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        User user = userService.login(loginRequest.getEmail(), loginRequest.getPassword());
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }

    @GetMapping("/export")
    public ResponseEntity<String> exportUsersToCSV() {
        return userService.exportToCSV();
    }

    @GetMapping("/filter")
    public List<User> filterByType(@RequestParam(required = false) String type) {
        if (type == null || type.isEmpty()) {
            return userService.getUsers();
        }
        return userService.filterByUserType(type.toUpperCase());
    }
}
