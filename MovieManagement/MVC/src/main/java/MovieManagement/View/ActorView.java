package MovieManagement.View;

import MovieManagement.Model.DTO.ActorFilm;
import MovieManagement.Model.Observable;
import MovieManagement.Model.Observer;
import MovieManagement.Model.Utils.LanguageManager;
import MovieManagement.Model.ViewModel.ActorViewModel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class ActorView extends JFrame implements Observer {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton, logoutButton, backButton;
    private JLabel titleLabel;

    public ActorView() {
        setupUI();
        LanguageManager.getInstance().addObserver(this::updateTexts);
    }

    private void setupUI() {
        LanguageManager lang = LanguageManager.getInstance();

        setTitle(lang.getString("actor.operations"));
        setSize(1400, 700);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        titleLabel = new JLabel(lang.getString("actor.operations"), SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        String[] columnNames = {
                lang.getString("column.id"),
                lang.getString("column.name"),
                lang.getString("column.birthDate"),
                lang.getString("column.nationality"),
                lang.getString("column.image"),
                lang.getString("column.filmRoles")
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

        setupImageRenderer();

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

    public Object[] showActorInputDialog(String title, String[] initialValues, String[] allMovies) {
        JTextField nameField = new JTextField(initialValues[0]);
        JTextField dobField = new JTextField(initialValues[1]);
        JTextField nationalityField = new JTextField(initialValues[2]);
        JTextField imageField = new JTextField(initialValues[3]);

        JPanel moviePanel = new JPanel();
        moviePanel.setLayout(new GridLayout(allMovies.length, 2, 5, 5));
        JCheckBox[] movieCheckBoxes = new JCheckBox[allMovies.length];
        JTextField[] roleTextFields = new JTextField[allMovies.length];

        for (int i = 0; i < allMovies.length; i++) {
            movieCheckBoxes[i] = new JCheckBox(allMovies[i]);
            roleTextFields[i] = new JTextField();
            roleTextFields[i].setEnabled(false);
            int finalI = i;
            movieCheckBoxes[i].addActionListener(e -> roleTextFields[finalI].setEnabled(movieCheckBoxes[finalI].isSelected()));
            moviePanel.add(movieCheckBoxes[i]);
            moviePanel.add(roleTextFields[i]);
        }

        Object[] message = {
                LanguageManager.getInstance().getString("column.name"), nameField,
                LanguageManager.getInstance().getString("column.birthDate"), dobField,
                LanguageManager.getInstance().getString("column.nationality"), nationalityField,
                LanguageManager.getInstance().getString("column.image"), imageField,
                LanguageManager.getInstance().getString("column.filmRoles"), new JScrollPane(moviePanel)
        };

        JOptionPane optionPane = new JOptionPane(message, JOptionPane.PLAIN_MESSAGE, JOptionPane.OK_CANCEL_OPTION);
        JDialog dialog = optionPane.createDialog(null, title);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);

        Object optionValue = optionPane.getValue();
        if (!(optionValue instanceof Integer) || (int) optionValue != JOptionPane.OK_OPTION) {
            return null;
        }

        java.util.List<String> selectedMovies = new java.util.ArrayList<>();
        java.util.List<String> roles = new java.util.ArrayList<>();
        for (int i = 0; i < allMovies.length; i++) {
            if (movieCheckBoxes[i].isSelected()) {
                selectedMovies.add(allMovies[i]);
                roles.add(roleTextFields[i].getText().trim());
            }
        }

        return new Object[]{
                nameField.getText().trim(),
                dobField.getText().trim(),
                nationalityField.getText().trim(),
                imageField.getText().trim(),
                selectedMovies.toArray(new String[0]),
                roles.toArray(new String[0])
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
        setTitle(lang.getString("actor.operations"));
        titleLabel.setText(lang.getString("actor.operations"));
    }

    @Override
    public void update(Observable obs) {
        ActorViewModel viewModel = (ActorViewModel) obs;
        tableModel.setRowCount(0);
        List<Map<String, Object>> actors = viewModel.getActorsAsMaps();
        for (Map<String, Object> actorMap : actors) {
            List<ActorFilm> actorFilmList = (List<ActorFilm>) actorMap.get("actorFilmList");
            StringBuilder filmRoles = new StringBuilder("<html>");
            if (actorFilmList != null) {
                for (ActorFilm actorFilm : actorFilmList) {
                    String movieName = viewModel.getMovieNameById(actorFilm.getIdFilm());
                    filmRoles.append(movieName).append(" (").append(actorFilm.getRole()).append(")<br>");
                }
                if (filmRoles.length() > 6) {
                    filmRoles.setLength(filmRoles.length() - 4);
                }
                filmRoles.append("</html>");
            }
            tableModel.addRow(new Object[]{
                    actorMap.get("idActor"),
                    actorMap.get("name"),
                    actorMap.get("birthDate"),
                    actorMap.get("nationality"),
                    "Loading...",
                    filmRoles.toString()
            });
        }
        loadImagesInBackground(actors, tableModel);
    }

    private void loadImagesInBackground(List<Map<String, Object>> actors, DefaultTableModel model) {
        SwingWorker<Object[][], Void> worker = new SwingWorker<>() {
            @Override
            protected Object[][] doInBackground() throws Exception {
                Object[][] data = new Object[actors.size()][6];
                for (int i = 0; i < actors.size(); i++) {
                    Map<String, Object> film = actors.get(i);
                    data[i][4] = toImageIcon((String) film.get("image"));
                }
                return data;
            }
            @Override
            protected void done() {
                try {
                    Object[][] data = get();
                    while (model.getRowCount() < actors.size()) {
                        model.addRow(new Object[model.getColumnCount()]);
                    }
                    for (int i = 0; i < actors.size(); i++) {
                        model.setValueAt(data[i][4], i, 4);
                    }
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                }
            }
        };
        worker.execute();
    }

    private ImageIcon toImageIcon(String path) {
        try {
            ImageIcon originalIcon = new ImageIcon(new URL(path));
            Image scaledImage = originalIcon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } catch (Exception e) {
            return null;
        }
    }

    private void setupImageRenderer() {
        DefaultTableCellRenderer imageRenderer = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                if (value instanceof ImageIcon) {
                    setIcon((ImageIcon) value);
                    setText(null);
                } else {
                    setIcon(null);
                    super.setValue(value);
                }
            }
        };
        imageRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        imageRenderer.setVerticalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(4).setCellRenderer(imageRenderer);
    }
}
