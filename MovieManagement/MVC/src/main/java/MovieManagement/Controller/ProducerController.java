package MovieManagement.Controller;

import MovieManagement.Model.DTO.Producer;
import MovieManagement.Model.Service.ProducerService;
import MovieManagement.Model.ViewModel.ProducerViewModel;
import MovieManagement.View.DistributionView;
import MovieManagement.View.MainView;
import MovieManagement.View.ProducerView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProducerController {
    private ProducerViewModel viewModel;
    private ProducerService producerService;
    private ProducerView view;
    private Map<Integer, String> movieNameMap;

    public ProducerController() throws IOException {
        this.producerService = new ProducerService();
        this.movieNameMap = producerService.getMovieNameMap();
        this.viewModel = new ProducerViewModel(producerService.getAllProducers(), movieNameMap);
        this.view = new ProducerView();
        this.viewModel.add(view);

        setupListeners();
        loadProducers();
    }

    private void setupListeners() {
        view.getAddButton().addActionListener(e -> {
            try {
                addProducer();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getEditButton().addActionListener(e -> {
            try {
                editProducer();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getDeleteButton().addActionListener(e -> {
            try {
                deleteProducer();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getLogoutButton().addActionListener(e -> handleLogout());
        view.getBackButton().addActionListener(e -> handleBack());
    }

    private void loadProducers() throws IOException {
        List<Producer> producers = producerService.getAllProducers();
        for (Producer producer : producers) {
            if (producer.getFilmList() == null) {
                producer.setFilmList(new ArrayList<>());
            }
            List<String> producedMovies = producerService.getMoviesByProducerId(producer.getIdProducer());
            producer.getFilmList().addAll(producedMovies);
        }
        viewModel.setProducers(producers);
    }

    private void addProducer() throws IOException {
        Object[] input = view.showProducerInputDialog("Add Producer", new String[]{"", "", ""});
        if (input != null) {
            int generatedId = producerService.getAllProducers().stream()
                    .mapToInt(Producer::getIdProducer)
                    .max()
                    .orElse(0) + 1;
            String name = (String) input[0];
            String email = (String) input[1];
            List<String> filmList = new ArrayList<>();
            Producer producer = new Producer(generatedId, name, email, filmList);
            producerService.addProducer(producer);
            loadProducers();
        }
    }

    private void editProducer() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to edit.");
            return;
        }
        int idProducer = (int) view.getTableModel().getValueAt(selectedRow, 0);
        String currentName = (String) view.getTableModel().getValueAt(selectedRow, 1);
        String currentEmail = view.getTableModel().getValueAt(selectedRow, 2).toString();
        Object[] input = view.showProducerInputDialog("Edit Producer", new String[]{currentName, currentEmail});
        if (input != null) {
            String name = (String) input[0];
            String email = (String) input[1];
            Producer producer = new Producer(idProducer, name, email, new ArrayList<>());
            producerService.updateProducer(producer);
            loadProducers();
        }
    }

    private void deleteProducer() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to delete.");
            return;
        }
        int idProducer = (int) view.getTableModel().getValueAt(selectedRow, 0);
        if (view.showConfirmationDialog("Are you sure you want to delete this producer?", "Delete producer")) {
            producerService.deleteProducer(idProducer);
            loadProducers();
        }
    }

    private void handleLogout() {
        view.dispose();
        new MainController(new MainView());
    }

    private void handleBack() {
        view.dispose();
        new DistributionView();
    }
}