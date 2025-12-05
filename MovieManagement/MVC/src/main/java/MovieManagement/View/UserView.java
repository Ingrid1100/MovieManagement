package MovieManagement.View;

import MovieManagement.Model.Observable;
import MovieManagement.Model.Observer;
import MovieManagement.Model.Utils.LanguageManager;
import MovieManagement.Model.ViewModel.UserViewModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserView extends JFrame implements Observer {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton, exportButton, filterButton, allUsersButton, logoutButton;
    private JLabel titleLabel;

    public UserView() {
        setupUI();
        LanguageManager.getInstance().addObserver(this::updateTexts);
    }

    private void setupUI() {
        LanguageManager lang = LanguageManager.getInstance();

        setTitle(lang.getString("user.operations"));
        setSize(1400, 700);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        titleLabel = new JLabel(lang.getString("user.operations"), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {
                lang.getString("column.id"),
                lang.getString("column.name"),
                lang.getString("column.email"),
                lang.getString("column.phoneNumber"),
                lang.getString("column.password"),
                lang.getString("column.userType")
        };
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addButton = new JButton(lang.getString("button.add"));
        editButton = new JButton(lang.getString("button.edit"));
        deleteButton = new JButton(lang.getString("button.delete"));
        exportButton = new JButton(lang.getString("button.export"));
        filterButton = new JButton(lang.getString("button.filter"));
        allUsersButton = new JButton(lang.getString("button.allUsers"));
        logoutButton = new JButton(lang.getString("button.logout"));

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(exportButton);
        buttonPanel.add(filterButton);
        buttonPanel.add(allUsersButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);
        setVisible(true);
    }

    public JTable getTable() {
        return table;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public JButton getExportButton() {
        return exportButton;
    }

    public JButton getFilterButton() {
        return filterButton;
    }

    public JButton getAllUsersButton() {
        return allUsersButton;
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }

    public String[] showUserInputDialog(String title, String[] initialValues) {
        JTextField nameField = new JTextField(initialValues[0]);
        JTextField emailField = new JTextField(initialValues[1]);
        JTextField phoneField = new JTextField(initialValues[2]);
        JTextField passwordField = new JTextField(initialValues[3]);
        JComboBox<String> userTypeComboBox = new JComboBox<>(new String[]{"EMPLOYEE", "MANAGER", "ADMIN"});
        userTypeComboBox.setSelectedItem(initialValues[4]);

        Object[] message = {
                LanguageManager.getInstance().getString("column.name") + ":", nameField,
                LanguageManager.getInstance().getString("column.email") + ":", emailField,
                LanguageManager.getInstance().getString("column.phoneNumber") + ":", phoneField,
                LanguageManager.getInstance().getString("column.password") + ":", passwordField,
                LanguageManager.getInstance().getString("column.userType") + ":", userTypeComboBox
        };

        int option = JOptionPane.showConfirmDialog(this, message, title, JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            return new String[]{
                    nameField.getText(),
                    emailField.getText(),
                    phoneField.getText(),
                    passwordField.getText(),
                    (String) userTypeComboBox.getSelectedItem()
            };
        }
        return null;
    }

    public String showUserTypeSelectionDialog(String title) {
        JComboBox<String> userTypeComboBox = new JComboBox<>(new String[]{"EMPLOYEE", "MANAGER", "ADMIN"});
        Object[] message = {"Select User Type:", userTypeComboBox};
        int option = JOptionPane.showConfirmDialog(this, message, title, JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            return (String) userTypeComboBox.getSelectedItem();
        }
        return null;
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    public boolean showConfirmationDialog(String message, String title) {
        int option = JOptionPane.showConfirmDialog(this, message, title, JOptionPane.YES_NO_OPTION);
        return option == JOptionPane.YES_OPTION;
    }

    private void updateTexts() {
        LanguageManager lang = LanguageManager.getInstance();
        setTitle(lang.getString("user.operations"));
        titleLabel.setText(lang.getString("user.operations"));
    }

    @Override
    public void update(Observable obs) {
        UserViewModel viewModel = (UserViewModel) obs;
        tableModel.setRowCount(0);
        viewModel.getUsers().forEach(user -> tableModel.addRow(new Object[]{
                user.getIdUser(),
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getPassword(),
                user.getUserType()
        }));
    }
}

