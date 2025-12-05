package MovieManagement.Controller;

import MovieManagement.Model.DTO.User;
import MovieManagement.Model.DTO.UserType;
import MovieManagement.Model.Export.ExportFormatCSV;
import MovieManagement.Model.Export.ExportFormat;
import MovieManagement.Model.Export.Exporter;
import MovieManagement.Model.Export.ExporterUser;
import MovieManagement.Model.Export.FactoryExporterUser;
import MovieManagement.Model.Service.UserService;
import MovieManagement.Model.ViewModel.UserViewModel;
import MovieManagement.View.MainView;
import MovieManagement.View.UserView;

import java.io.IOException;
import java.util.List;

public class UserController {
    private UserViewModel viewModel;
    private UserService service;
    private UserView view;

    public UserController() throws IOException {
        this.service = new UserService();
        this.viewModel = new UserViewModel(service.getAllUsers());
        this.view = new UserView();
        this.viewModel.add(view);

        setupListeners();
        loadUsers();
    }

    private void setupListeners() {
        view.getAddButton().addActionListener(e -> {
            try {
                addUser();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getEditButton().addActionListener(e -> {
            try {
                editUser();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getDeleteButton().addActionListener(e -> {
            try {
                deleteUser();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getExportButton().addActionListener(e -> {
            try {
                exportToCSV();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getFilterButton().addActionListener(e -> filterUsersByType());
        view.getAllUsersButton().addActionListener(e -> {
            try {
                loadUsers();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        view.getLogoutButton().addActionListener(e -> handleLogout());
    }

    private void loadUsers() throws IOException {
        List<User> users = service.getAllUsers();
        viewModel.setUsers(users);
    }

    private void addUser() throws IOException {
        String[] input = view.showUserInputDialog("Add User", new String[]{"", "", "", "", "", ""});
        if (input != null) {
            User user = new User(input[0], input[1], input[2], input[3], UserType.valueOf(input[4]));
            service.addUser(user);
            loadUsers();
        }
    }

    private void editUser() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to edit.");
            return;
        }

        int idUser = (int) view.getTableModel().getValueAt(selectedRow, 0);
        String currentName = (String) view.getTableModel().getValueAt(selectedRow, 1);
        String currentEmail = (String) view.getTableModel().getValueAt(selectedRow, 2);
        String currentPhone = (String) view.getTableModel().getValueAt(selectedRow, 3);
        Object passwordObj = view.getTableModel().getValueAt(selectedRow, 4);
        String currentPassword = passwordObj != null ? passwordObj.toString() : "";
        Object typeObj = view.getTableModel().getValueAt(selectedRow, 5);
        String currentUserType = typeObj != null ? typeObj.toString() : "";

        String[] input = view.showUserInputDialog("Edit User", new String[]{currentName, currentEmail, currentPhone, currentPassword, currentUserType});
        if (input != null) {
            User user = new User(idUser, input[0], input[1], input[2], input[3], UserType.valueOf(input[4]));
            service.updateUser(user);
            loadUsers();
        }
    }

    private void deleteUser() throws IOException {
        int selectedRow = view.getTable().getSelectedRow();
        if (selectedRow == -1) {
            view.showMessage("Please select a row to delete.");
            return;
        }

        int idUser = (int) view.getTableModel().getValueAt(selectedRow, 0);
        if (view.showConfirmationDialog("Are you sure you want to delete this user?", "Delete User")) {
            service.deleteUser(idUser);
            loadUsers();
        }
    }

    private void exportToCSV() throws IOException {
        try {
        	FactoryExporterUser factory = new FactoryExporterUser();
        	Exporter exporter = factory.create(new ExportFormatCSV());
        	exporter.exportData(service.getAllUsers(), "users.csv");
            view.showMessage("Users exported to users.csv");
        } catch (Exception e) {
            view.showMessage("Error exporting users: " + e.getMessage());
        }
    }

    private void filterUsersByType() {
        String selectedUserType = view.showUserTypeSelectionDialog("Filter by User Type");
        if (selectedUserType != null && !selectedUserType.isEmpty()) {
            try {
                List<User> filteredUsers = service.filterUsersByType(UserType.valueOf(selectedUserType));
                viewModel.setUsers(filteredUsers);
            } catch (IOException e) {
                view.showMessage("Error filtering users: " + e.getMessage());
            }
        } else {
            view.showMessage("Please select a valid user type.");
        }
    }

    private void handleLogout() {
        view.dispose();
        new MainController(new MainView());
    }
}
