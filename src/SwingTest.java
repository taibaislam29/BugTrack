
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
                dashboardPanel.setLayout(new java.awt.GridLayout(3, 1, 10, 10));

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
                dashboardPanel.add(dashboardLabel);
                dashboardPanel.add(reportButton);
                dashboardPanel.add(viewButton);
                dashboard.add(dashboardPanel);
                dashboard.setSize(600, 400);
                dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                dashboard.setLocationRelativeTo(null);
                dashboard.setVisible(true);

                window.dispose();
            });

            JPanel panel = new JPanel();
            panel.setLayout(new java.awt.GridLayout(2, 1, 10, 10));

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