package MovieManagement.Controller;

import MovieManagement.Model.DTO.User;
import MovieManagement.Model.Service.UserService;
import MovieManagement.View.MainView;

import java.io.IOException;

public class MainController {
    private final MainView mainView;
    private final UserService userService;

    public MainController(MainView mainView) {
        this.mainView = mainView;
        this.userService = new UserService();
        setupListeners();
    }

    private void setupListeners() {
        mainView.getLoginButton().addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String email = mainView.getEmailField().getText();
        String password = new String(mainView.getPasswordField().getPassword());
        try {
            User user = userService.login(email, password);
            if (user != null) {
                mainView.showMessage("Login successful! Welcome, " + user.getName());
                openUserSpecificWindow(user.getUserType().name());
            } else {
                mainView.showMessage("Invalid credentials. Please try again.");
            }
        } catch (IOException ex) {
            mainView.showMessage("Error during login: " + ex.getMessage());
        }
    }

    private void openUserSpecificWindow(String userType) throws IOException {
        mainView.dispose();
        switch (userType.toUpperCase()) {
            case "EMPLOYEE":
                new FilmController();
                break;
            case "MANAGER":
                new DistributionController();
                break;
            case "ADMIN":
                new UserController();
                break;
            default:
                mainView.showMessage("Unknown user type: " + userType);
        }
    }
}