package MovieManagement.Controller;

import MovieManagement.View.DistributionView;
import MovieManagement.View.MainView;

import java.io.IOException;

public class DistributionController {
    private final DistributionView distributionView;

    public DistributionController() {
        this.distributionView = new DistributionView();
        setupListeners();
    }

    private void setupListeners() {
        distributionView.getActorOperationsButton().addActionListener(e -> {
            try {
                openActorView();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        distributionView.getRegizorOperationsButton().addActionListener(e -> {
            try {
                openRegizorView();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        distributionView.getScenaristOperationsButton().addActionListener(e -> {
            try {
                openScenaristView();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        distributionView.getProducerOperationsButton().addActionListener(e -> {
            try {
                openProducerView();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        distributionView.getMovieOperationsButton().addActionListener(e -> {
            try {
                openFilmView();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        distributionView.getLogoutButton().addActionListener(e -> handleLogout());
    }

    private void openActorView() throws IOException {
        new ActorController();
        distributionView.setVisible(false);
    }

    private void openRegizorView() throws IOException {
        new RegizorController();
        distributionView.setVisible(false);
    }

    private void openScenaristView() throws IOException {
        new ScenaristController();
        distributionView.setVisible(false);
    }

    private void openProducerView() throws IOException {
        new ProducerController();
        distributionView.setVisible(false);
    }

    private void openFilmView() throws IOException {
        new FilmControllerManager();
        distributionView.setVisible(false);
    }

    private void handleLogout() {
        distributionView.dispose();
        new MainController(new MainView());
    }
}