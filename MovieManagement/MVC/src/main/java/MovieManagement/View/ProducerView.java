package MovieManagement.View;

import MovieManagement.Model.Observable;
import MovieManagement.Model.Observer;
import MovieManagement.Model.Utils.LanguageManager;
import MovieManagement.Model.ViewModel.ProducerViewModel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ProducerView extends JFrame implements Observer {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton, logoutButton, backButton;
    private JLabel titleLabel;

    public ProducerView() {
        setupUI();
        LanguageManager.getInstance().addObserver(this::updateTexts);
    }

    private void setupUI() {
        LanguageManager lang = LanguageManager.getInstance();

        setTitle(lang.getString("producer.operations"));
        setSize(1400, 700);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        titleLabel = new JLabel(lang.getString("producer.operations"), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {
                lang.getString("column.id"),
                lang.getString("column.name"),
                lang.getString("column.email"),
                lang.getString("column.films")
        };

        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setRowHeight(120);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addButton = new JButton(lang.getString("button.add"));
        editButton = new JButton(lang.getString("button.edit"));
        deleteButton = new JButton(lang.getString("button.delete"));
        logoutButton = new JButton(lang.getString("button.logout"));
        backButton = new JButton(lang.getString("button.back"));

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(logoutButton);
        buttonPanel.add(backButton);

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

    public JButton getLogoutButton() {
        return logoutButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JLabel getTitleLabel() {
        return titleLabel;
    }

    public Object[] showProducerInputDialog(String title, String[] initialValues) {
        JTextField nameField = new JTextField(initialValues[0]);
        JTextField emailField = new JTextField(initialValues[1]);
        Object[] message = {
                LanguageManager.getInstance().getString("column.name"), nameField,
                LanguageManager.getInstance().getString("column.email"), emailField
        };
        JOptionPane optionPane = new JOptionPane(message, JOptionPane.PLAIN_MESSAGE, JOptionPane.OK_CANCEL_OPTION);
        JDialog dialog = optionPane.createDialog(null, title);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
        Object optionValue = optionPane.getValue();
        if (!(optionValue instanceof Integer) || (int) optionValue != JOptionPane.OK_OPTION) {
            return null;
        }
        return new Object[]{
                nameField.getText().trim(),
                emailField.getText().trim()
        };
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
        setTitle(lang.getString("producer.operations"));
        titleLabel.setText(lang.getString("producer.operations"));
    }

    @Override
    public void update(Observable obs) {
        ProducerViewModel viewModel = (ProducerViewModel) obs;
        tableModel.setRowCount(0);
        List<Map<String, Object>> producers = viewModel.getProducersAsMaps();
        for (Map<String, Object> producer : producers) {
            List<String> filmList = (List<String>) producer.get("filmList");
            StringBuilder filmRoles = new StringBuilder("<html>");
            if (filmList != null) {
                for (String movieTitle : filmList) {
                    filmRoles.append(movieTitle).append("<br>");
                }
                if (filmRoles.length() > 4) {
                    filmRoles.setLength(filmRoles.length() - 2);
                }
                filmRoles.append("</html>");
            }
            tableModel.addRow(new Object[]{
                    producer.get("idProducer"),
                    producer.get("name"),
                    producer.get("email"),
                    filmRoles.toString()
            });
        }
    }
}