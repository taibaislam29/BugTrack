import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class SwingTest {

        private final BugRepository repository = new FileBugRepository();

        private JFrame dashboard;

        private final Color cream = new Color(245, 240, 232);
        private final Color sage = new Color(220, 229, 216);
        private final Color darkSage = new Color(168, 184, 160);
        private final Color green = new Color(51, 75, 58);
        private final Color terracotta = new Color(183, 125, 105);

        public static void main(String[] args) {
                SwingUtilities.invokeLater(() -> {
                        SwingTest app = new SwingTest();

                        try {
                                app.repository.loadBugs();
                                app.showWelcome();
                        } catch (IOException ex) {
                                app.showError(ex.getMessage());
                        }
                });
        }

        private void showWelcome() {

                JFrame window = new JFrame("BugTrack");

                JLabel label = new JLabel(
                                "Welcome to BugTrack!", JLabel.CENTER);

                label.setFont(new Font("Georgia", Font.BOLD, 26));
                label.setForeground(green);

                JButton startButton = createButton(
                                "Start BugTrack", terracotta);

                startButton.setForeground(Color.WHITE);

                startButton.addActionListener(e -> {
                        showDashboard();
                        window.dispose();
                });

                JPanel panel = new JPanel(
                                new GridLayout(2, 1, 10, 10));

                panel.setBackground(cream);
                panel.setBorder(BorderFactory.createEmptyBorder(
                                30, 35, 30, 35));

                panel.add(label);
                panel.add(startButton);

                window.add(panel);
                window.setSize(500, 300);
                window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                window.setLocationRelativeTo(null);
                window.setVisible(true);
        }

        private void showDashboard() {

                dashboard = new JFrame("BugTrack Dashboard");

                JPanel panel = new JPanel(
                                new GridLayout(7, 1, 10, 10));

                panel.setBackground(cream);
                panel.setBorder(BorderFactory.createEmptyBorder(
                                20, 25, 20, 25));

                JLabel heading = new JLabel(
                                "Welcome to BugTrack!", JLabel.CENTER);

                heading.setFont(new Font("Georgia", Font.BOLD, 24));
                heading.setForeground(green);

                JButton report = createButton("Report a Bug", sage);
                JButton view = createButton("View All Bugs", darkSage);
                JButton update = createButton("Update Bug Status", sage);
                JButton search = createButton("Search Bugs", darkSage);
                JButton filter = createButton("Filter Bugs", sage);
                JButton exit = createButton("Exit", terracotta);

                report.addActionListener(e -> reportBug());

                view.addActionListener(e -> showBugs(repository.getBugs(), "All Reported Bugs"));

                update.addActionListener(e -> updateStatus());
                search.addActionListener(e -> searchBugs());
                filter.addActionListener(e -> filterBugs());
                exit.addActionListener(e -> dashboard.dispose());

                panel.add(heading);
                panel.add(report);
                panel.add(view);
                panel.add(update);
                panel.add(search);
                panel.add(filter);
                panel.add(exit);

                dashboard.add(panel);
                dashboard.setSize(650, 550);
                dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                dashboard.setLocationRelativeTo(null);
                dashboard.setVisible(true);
        }

        private JButton createButton(String text, Color color) {

                JButton button = new JButton(text);

                button.setFont(new Font("Segoe UI", Font.BOLD, 16));
                button.setBackground(color);
                button.setForeground(green);
                button.setFocusPainted(false);
                button.setOpaque(true);

                button.setBorder(BorderFactory.createLineBorder(
                                new Color(140, 160, 135), 1));

                return button;
        }

        private void reportBug() {

                JTextField titleField = new JTextField(20);
                JTextArea descriptionField = new JTextArea(4, 20);

                descriptionField.setLineWrap(true);
                descriptionField.setWrapStyleWord(true);

                JComboBox<String> typeBox = new JComboBox<>(
                                new String[] { "SOFTWARE", "UI" });

                JComboBox<Priority> priorityBox = new JComboBox<>(Priority.values());

                JPanel form = new JPanel(
                                new GridLayout(4, 2, 10, 10));

                form.add(new JLabel("Bug Title:"));
                form.add(titleField);

                form.add(new JLabel("Description:"));
                form.add(new JScrollPane(descriptionField));

                form.add(new JLabel("Bug Type:"));
                form.add(typeBox);

                form.add(new JLabel("Priority:"));
                form.add(priorityBox);

                int result = JOptionPane.showConfirmDialog(
                                dashboard, form, "Report a New Bug",
                                JOptionPane.OK_CANCEL_OPTION,
                                JOptionPane.PLAIN_MESSAGE);

                if (result != JOptionPane.OK_OPTION) {
                        return;
                }

                try {
                        int id = repository.generateNextId();

                        String title = titleField.getText();
                        String description = descriptionField.getText();

                        Priority priority = (Priority) priorityBox.getSelectedItem();

                        Bug bug;

                        // Inheritance and polymorphism
                        if ("UI".equals(typeBox.getSelectedItem())) {
                                bug = new UIBug(
                                                id, title, description,
                                                priority, Status.OPEN);
                        } else {
                                bug = new SoftwareBug(
                                                id, title, description,
                                                priority, Status.OPEN);
                        }

                        repository.addBug(bug);

                        JOptionPane.showMessageDialog(
                                        dashboard,
                                        "Bug saved successfully!\n\n"
                                                        + "Bug ID: " + id
                                                        + "\nType: " + bug.getBugType()
                                                        + "\nTitle: " + bug.getTitle()
                                                        + "\nPriority: " + bug.getPriority()
                                                        + "\nStatus: " + bug.getStatus());

                } catch (IllegalArgumentException | IOException ex) {
                        showError(ex.getMessage());
                }
        }

        private void showBugs(List<Bug> bugs, String heading) {

                if (bugs.isEmpty()) {
                        JOptionPane.showMessageDialog(
                                        dashboard, "No matching bugs found!");
                        return;
                }

                String[] columns = {
                                "ID", "Type", "Title",
                                "Description", "Priority", "Status"
                };

                DefaultTableModel model = new DefaultTableModel(columns, 0) {

                        @Override
                        public boolean isCellEditable(
                                        int row, int column) {
                                return false;
                        }
                };

                for (Bug bug : bugs) {
                        model.addRow(new Object[] {
                                        bug.getId(),
                                        bug.getBugType(),
                                        bug.getTitle(),
                                        bug.getDescription(),
                                        bug.getPriority(),
                                        bug.getStatus()
                        });
                }

                JTable table = new JTable(model);

                table.setRowHeight(28);
                table.setFillsViewportHeight(true);
                table.setAutoCreateRowSorter(true);
                table.setSelectionBackground(darkSage);
                table.getTableHeader().setBackground(sage);

                JScrollPane scrollPane = new JScrollPane(table);

                scrollPane.setPreferredSize(
                                new Dimension(850, 300));

                JOptionPane.showMessageDialog(
                                dashboard, scrollPane, heading,
                                JOptionPane.PLAIN_MESSAGE);
        }

        private void updateStatus() {

                List<Bug> bugs = repository.getBugs();

                if (bugs.isEmpty()) {
                        JOptionPane.showMessageDialog(
                                        dashboard, "No bugs found!");
                        return;
                }

                StringBuilder bugList = new StringBuilder();

                for (Bug bug : bugs) {
                        bugList.append("ID: ")
                                        .append(bug.getId())
                                        .append(" | ")
                                        .append(bug.getTitle())
                                        .append(" | ")
                                        .append(bug.getStatus())
                                        .append("\n");
                }

                String input = JOptionPane.showInputDialog(
                                dashboard,
                                "Enter the Bug ID to update:\n\n" + bugList);

                if (input == null) {
                        return;
                }

                try {
                        int id = Integer.parseInt(input.trim());

                        Bug bug = repository.searchBug(id);

                        if (bug == null) {
                                showError("Bug ID not found!");
                                return;
                        }

                        Status status = (Status) JOptionPane.showInputDialog(
                                        dashboard,
                                        "Choose the new status:",
                                        "Update Bug Status",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null,
                                        Status.values(),
                                        bug.getStatus());

                        if (status == null) {
                                return;
                        }

                        if (repository.updateBugStatus(id, status)) {
                                JOptionPane.showMessageDialog(
                                                dashboard,
                                                "Bug status updated successfully!\n"
                                                                + "Bug ID: " + id
                                                                + "\nNew Status: " + status);
                        } else {
                                showError("Bug not found!");
                        }

                } catch (NumberFormatException ex) {
                        showError("Please enter a valid Bug ID.");
                } catch (IOException ex) {
                        showError(ex.getMessage());
                }
        }

        private void searchBugs() {

                String[] options = { "Bug ID", "Keyword" };

                String choice = (String) JOptionPane.showInputDialog(
                                dashboard,
                                "Choose search method:",
                                "Search Bugs",
                                JOptionPane.QUESTION_MESSAGE,
                                null, options, options[0]);

                if (choice == null) {
                        return;
                }

                String input = JOptionPane.showInputDialog(
                                dashboard, "Enter " + choice + ":");

                if (input == null || input.isBlank()) {
                        return;
                }

                if (choice.equals("Bug ID")) {

                        try {
                                int id = Integer.parseInt(input.trim());

                                Bug bug = repository.searchBug(id);

                                if (bug == null) {
                                        showError("Bug not found!");
                                } else {
                                        showBugs(List.of(bug), "Search Result");
                                }

                        } catch (NumberFormatException ex) {
                                showError("Invalid Bug ID!");
                        }

                } else {
                        showBugs(
                                        repository.searchByKeyword(input),
                                        "Keyword Search Results");
                }
        }

        private void filterBugs() {

                String[] options = { "Priority", "Status" };

                String choice = (String) JOptionPane.showInputDialog(
                                dashboard,
                                "Filter bugs by:",
                                "Filter Bugs",
                                JOptionPane.QUESTION_MESSAGE,
                                null, options, options[0]);

                if (choice == null) {
                        return;
                }

                if (choice.equals("Priority")) {

                        Priority priority = (Priority) JOptionPane.showInputDialog(
                                        dashboard,
                                        "Choose priority:",
                                        "Filter by Priority",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null,
                                        Priority.values(),
                                        Priority.LOW);

                        if (priority != null) {
                                showBugs(
                                                repository.filterByPriority(priority),
                                                "Filtered Bugs: " + priority);
                        }

                } else {

                        Status status = (Status) JOptionPane.showInputDialog(
                                        dashboard,
                                        "Choose status:",
                                        "Filter by Status",
                                        JOptionPane.QUESTION_MESSAGE,
                                        null,
                                        Status.values(),
                                        Status.OPEN);

                        if (status != null) {
                                showBugs(
                                                repository.filterByStatus(status),
                                                "Filtered Bugs: " + status);
                        }
                }
        }

        private void showError(String message) {

                JOptionPane.showMessageDialog(
                                dashboard, message,
                                "BugTrack Error",
                                JOptionPane.ERROR_MESSAGE);
        }
}