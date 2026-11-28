
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class SwingTest {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("BugTrack");

            JLabel label = new JLabel(
                    "Welcome to BugTrack!",
                    JLabel.CENTER);

            JButton startButton = new JButton("Start BugTrack");
            startButton.addActionListener(e -> {
                JFrame dashboard = new JFrame("BugTrack Dashboard");

                JLabel dashboardLabel = new JLabel(
                        "Welcome to BugTrack Dashboard!",
                        JLabel.CENTER);

                JPanel dashboardPanel = new JPanel();
                dashboardPanel.setLayout(new java.awt.GridLayout(6, 1, 10, 10));

                JButton reportButton = new JButton("Report a Bug");

                reportButton.addActionListener(event -> {

                    JTextField titleField = new JTextField(20);
                    JTextArea descriptionField = new JTextArea(3, 20);

                    JComboBox<String> priorityBox = new JComboBox<>(
                            new String[] { "LOW", "MEDIUM", "HIGH" });

                    JPanel form = new JPanel(
                            new java.awt.GridLayout(3, 2, 10, 10));

                    form.add(new JLabel("Bug Title:"));
                    form.add(titleField);

                    form.add(new JLabel("Description:"));
                    form.add(descriptionField);

                    form.add(new JLabel("Priority:"));
                    form.add(priorityBox);

                    int result = JOptionPane.showConfirmDialog(
                            dashboard,
                            form,
                            "Report a New Bug",
                            JOptionPane.OK_CANCEL_OPTION,
                            JOptionPane.PLAIN_MESSAGE);

                    if (result == JOptionPane.OK_OPTION) {

                        String title = titleField.getText().trim();
                        String description = descriptionField.getText().trim();
                        String priority = (String) priorityBox.getSelectedItem();

                        if (title.isEmpty() || description.isEmpty()) {

                            JOptionPane.showMessageDialog(
                                    dashboard,
                                    "Please fill in all fields!");

                        } else {

                            JOptionPane.showMessageDialog(
                                    dashboard,
                                    "Bug Report Preview!\n\n" +
                                            "Title: " + title +
                                            "\nDescription: " + description +
                                            "\nPriority: " + priority +
                                            "\nStatus: OPEN");

                            String safeTitle = title.replaceAll("[\\r\\n|]", " ");
                            String safeDescription = description.replaceAll("[\\r\\n|]", " ");

                            String filePath = new java.io.File("src").isDirectory()
                                    ? "src/bugs.txt"
                                    : "bugs.txt";

                            try (FileWriter writer = new FileWriter(filePath, true)) {

                                writer.write(
                                        "Title: " + safeTitle +
                                                " | Description: " + safeDescription +
                                                " | Priority: " + priority +
                                                " | Status: OPEN" +
                                                System.lineSeparator());

                                JOptionPane.showMessageDialog(
                                        dashboard,
                                        "Bug saved successfully!\n\n" +
                                                "Title: " + title +
                                                "\nPriority: " + priority +
                                                "\nStatus: OPEN");

                            } catch (IOException ex) {

                                JOptionPane.showMessageDialog(
                                        dashboard,
                                        "Error saving bug: " + ex.getMessage(),
                                        "Save Error",
                                        JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }

                });

                JButton viewButton = new JButton("View All Bugs");

                viewButton.addActionListener(event -> {

                    String[] columns = {
                            "Title", "Description", "Priority", "Status"
                    };

                    DefaultTableModel model = new DefaultTableModel(columns, 0);

                    String filePath = new java.io.File("src").isDirectory()
                            ? "src/bugs.txt"
                            : "bugs.txt";

                    try (java.util.Scanner scanner = new java.util.Scanner(new java.io.File(filePath))) {

                        while (scanner.hasNextLine()) {

                            String line = scanner.nextLine();

                            String[] parts = line.split(" \\| ", -1);

                            if (parts.length == 4) {

                                String title = parts[0].replaceFirst("^Title: ", "");
                                String description = parts[1].replaceFirst("^Description: ", "");
                                String priority = parts[2].replaceFirst("^Priority: ", "");
                                String status = parts[3].replaceFirst("^Status: ", "");

                                model.addRow(new Object[] {
                                        title, description, priority, status
                                });
                            }
                        }

                    } catch (java.io.FileNotFoundException ex) {

                        JOptionPane.showMessageDialog(
                                dashboard,
                                "No saved bugs found yet.");

                        return;
                    }

                    JTable table = new JTable(model);
                    table.setFillsViewportHeight(true);

                    JScrollPane scrollPane = new JScrollPane(table);
                    scrollPane.setPreferredSize(new java.awt.Dimension(750, 300));

                    JOptionPane.showMessageDialog(
                            dashboard,
                            scrollPane,
                            "All Reported Bugs",
                            JOptionPane.PLAIN_MESSAGE);
                });
                JButton updateButton = new JButton("Update Bug Status");

                updateButton.addActionListener(event -> {

                    String filePath = new java.io.File("src").isDirectory()
                            ? "src/bugs.txt"
                            : "bugs.txt";

                    try {
                        java.nio.file.Path path = java.nio.file.Paths.get(filePath);

                        if (!java.nio.file.Files.exists(path)) {
                            JOptionPane.showMessageDialog(dashboard, "No bugs found!");
                            return;
                        }

                        java.util.List<String> bugs = java.nio.file.Files.readAllLines(path);

                        if (bugs.isEmpty()) {
                            JOptionPane.showMessageDialog(dashboard, "No bugs found!");
                            return;
                        }

                        StringBuilder bugList = new StringBuilder();

                        for (int i = 0; i < bugs.size(); i++) {
                            bugList.append(i + 1)
                                    .append(". ")
                                    .append(bugs.get(i))
                                    .append("\n");
                        }

                        String input = JOptionPane.showInputDialog(
                                dashboard,
                                "Enter the number of the bug to update:\n\n"
                                        + bugList.toString());

                        if (input == null)
                            return;

                        int bugNumber;

                        try {
                            bugNumber = Integer.parseInt(input.trim());
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(dashboard, "Invalid bug number!");
                            return;
                        }

                        if (bugNumber < 1 || bugNumber > bugs.size()) {
                            JOptionPane.showMessageDialog(dashboard, "Bug not found!");
                            return;
                        }

                        int index = bugNumber - 1;
                        String oldBug = bugs.get(index);

                        if (!oldBug.contains(" | Status: ")) {
                            JOptionPane.showMessageDialog(
                                    dashboard, "This bug has an invalid format.");
                            return;
                        }

                        String[] statuses = { "OPEN", "IN_PROGRESS", "FIXED" };

                        String newStatus = (String) JOptionPane.showInputDialog(
                                dashboard,
                                "Choose the new status:",
                                "Update Bug Status",
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                statuses,
                                statuses[0]);

                        if (newStatus == null)
                            return;

                        String updatedBug = oldBug.replaceFirst(
                                " \\| Status: [^|]*$",
                                " | Status: " + newStatus);

                        bugs.set(index, updatedBug);

                        java.nio.file.Files.write(path, bugs);

                        JOptionPane.showMessageDialog(
                                dashboard,
                                "Bug status updated successfully!\nNew status: " + newStatus);

                    } catch (java.io.IOException ex) {
                        JOptionPane.showMessageDialog(
                                dashboard,
                                "Error updating bug: " + ex.getMessage());
                    }
                });

                JButton searchButton = new JButton("Search Bugs");

                searchButton.addActionListener(event -> {

                    String keyword = JOptionPane.showInputDialog(
                            dashboard,
                            "Enter bug title or search keyword:");

                    if (keyword == null || keyword.trim().isEmpty()) {
                        return;
                    }

                    String filePath = new java.io.File("src").isDirectory()
                            ? "src/bugs.txt"
                            : "bugs.txt";

                    String[] columns = {
                            "Title", "Description", "Priority", "Status"
                    };

                    DefaultTableModel model = new DefaultTableModel(columns, 0);

                    try (java.util.Scanner scanner = new java.util.Scanner(new java.io.File(filePath))) {

                        while (scanner.hasNextLine()) {

                            String line = scanner.nextLine();

                            if (line.toLowerCase().contains(
                                    keyword.trim().toLowerCase())) {

                                String[] parts = line.split(" \\| ", -1);

                                if (parts.length == 4) {

                                    String title = parts[0].replaceFirst("^Title: ", "");

                                    String description = parts[1].replaceFirst("^Description: ", "");

                                    String priority = parts[2].replaceFirst("^Priority: ", "");

                                    String status = parts[3].replaceFirst("^Status: ", "");

                                    model.addRow(new Object[] {
                                            title, description, priority, status
                                    });
                                }
                            }
                        }

                    } catch (java.io.FileNotFoundException ex) {
                        JOptionPane.showMessageDialog(
                                dashboard, "No saved bugs found!");
                        return;
                    }

                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(
                                dashboard, "No matching bugs found!");
                        return;
                    }

                    JTable table = new JTable(model);

                    JScrollPane scrollPane = new JScrollPane(table);
                    scrollPane.setPreferredSize(
                            new java.awt.Dimension(750, 300));

                    JOptionPane.showMessageDialog(
                            dashboard,
                            scrollPane,
                            "Search Results",
                            JOptionPane.PLAIN_MESSAGE);
                });
                JButton filterButton = new JButton("Filter Bugs");

                filterButton.addActionListener(event -> {

                    String[] filterTypes = { "Priority", "Status" };

                    String filterType = (String) JOptionPane.showInputDialog(
                            dashboard,
                            "What would you like to filter?",
                            "Filter Bugs",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            filterTypes,
                            filterTypes[0]);

                    if (filterType == null)
                        return;

                    String[] choices;

                    if (filterType.equals("Priority")) {
                        choices = new String[] { "LOW", "MEDIUM", "HIGH" };
                    } else {
                        choices = new String[] { "OPEN", "IN_PROGRESS", "FIXED" };
                    }

                    String selected = (String) JOptionPane.showInputDialog(
                            dashboard,
                            "Choose " + filterType + ":",
                            "Filter Bugs",
                            JOptionPane.QUESTION_MESSAGE,
                            null,
                            choices,
                            choices[0]);

                    if (selected == null)
                        return;

                    String[] columns = {
                            "Title", "Description", "Priority", "Status"
                    };

                    DefaultTableModel model = new DefaultTableModel(columns, 0);

                    String filePath = new java.io.File("src").isDirectory()
                            ? "src/bugs.txt"
                            : "bugs.txt";

                    try (java.util.Scanner scanner = new java.util.Scanner(new java.io.File(filePath))) {

                        while (scanner.hasNextLine()) {

                            String line = scanner.nextLine();
                            String[] parts = line.split(" \\| ", -1);

                            if (parts.length != 4)
                                continue;

                            String title = parts[0].replaceFirst("^Title: ", "");
                            String description = parts[1].replaceFirst("^Description: ", "");
                            String priority = parts[2].replaceFirst("^Priority: ", "");
                            String status = parts[3].replaceFirst("^Status: ", "");

                            boolean matches;

                            if (filterType.equals("Priority")) {
                                matches = priority.equalsIgnoreCase(selected);
                            } else {
                                matches = status.equalsIgnoreCase(selected);
                            }

                            if (matches) {
                                model.addRow(new Object[] {
                                        title, description, priority, status
                                });
                            }
                        }

                    } catch (java.io.FileNotFoundException ex) {
                        JOptionPane.showMessageDialog(
                                dashboard, "No saved bugs found!");
                        return;
                    }

                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(
                                dashboard, "No bugs match this filter.");
                        return;
                    }

                    JTable table = new JTable(model);
                    table.setRowHeight(28);
                    table.setFillsViewportHeight(true);

                    JScrollPane scrollPane = new JScrollPane(table);
                    scrollPane.setPreferredSize(
                            new java.awt.Dimension(750, 300));

                    JOptionPane.showMessageDialog(
                            dashboard,
                            scrollPane,
                            "Filtered Bugs: " + selected,
                            JOptionPane.PLAIN_MESSAGE);
                });
                dashboardPanel.add(dashboardLabel);
                dashboardPanel.add(searchButton);
                dashboardPanel.add(reportButton);
                dashboardPanel.add(viewButton);
                dashboardPanel.add(updateButton);
                dashboardPanel.add(searchButton);
                dashboardPanel.add(filterButton);
                dashboardPanel.setBackground(new java.awt.Color(245, 240, 232));

                dashboardPanel.setBorder(
                        javax.swing.BorderFactory.createEmptyBorder(20, 25, 20, 25));

                // Dashboard heading
                dashboardLabel.setText("Welcome to BugTrack!");
                dashboardLabel.setFont(
                        new java.awt.Font("Georgia", java.awt.Font.BOLD, 24));
                dashboardLabel.setForeground(
                        new java.awt.Color(70, 89, 74));

                // Dashboard buttons
                JButton[] dashboardButtons = {
                        reportButton,
                        viewButton,
                        updateButton,
                        searchButton,
                        filterButton
                };

                for (int i = 0; i < dashboardButtons.length; i++) {

                    JButton button = dashboardButtons[i];

                    button.setFont(
                            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));

                    if (i % 2 == 0) {
                        button.setBackground(
                                new java.awt.Color(220, 229, 216));
                    } else {
                        button.setBackground(
                                new java.awt.Color(168, 184, 160));
                    }

                    button.setForeground(
                            new java.awt.Color(51, 75, 58));

                    button.setFocusPainted(false);
                    button.setOpaque(true);

                    button.setBorder(
                            javax.swing.BorderFactory.createLineBorder(
                                    new java.awt.Color(140, 160, 135), 1));
                }
                dashboard.add(dashboardPanel);
                dashboard.setSize(650, 550);
                dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                dashboard.setLocationRelativeTo(null);
                dashboard.setVisible(true);

                window.dispose();
            });

            JPanel panel = new JPanel();
            panel.setLayout(new java.awt.GridLayout(2, 1, 10, 10));

            panel.setBackground(new java.awt.Color(247, 241, 233));

            panel.setBorder(
                    javax.swing.BorderFactory.createEmptyBorder(30, 35, 30, 35));

            label.setFont(
                    new java.awt.Font("Georgia", java.awt.Font.BOLD, 26));
            label.setForeground(new java.awt.Color(70, 89, 74));

            startButton.setFont(
                    new java.awt.Font("Segoe UI Semibold", java.awt.Font.PLAIN, 18));

            startButton.setBackground(new java.awt.Color(183, 125, 105));
            startButton.setForeground(java.awt.Color.WHITE);
            startButton.setFocusPainted(false);
            startButton.setOpaque(true);

            startButton.setBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            new java.awt.Color(155, 100, 83), 1));
            panel.add(label);
            panel.add(startButton);

            window.add(panel);
            window.setSize(500, 300);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}