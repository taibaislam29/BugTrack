
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.io.FileWriter;
import java.io.IOException;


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
                dashboardPanel.setLayout(new java.awt.GridLayout(2, 1, 10, 10));

                JButton reportButton = new JButton("Report a Bug");

                reportButton.addActionListener(event -> {
                    String title = JOptionPane.showInputDialog(
                            dashboard,
                            "Enter Bug Title:");
                    String description = JOptionPane.showInputDialog(
                            dashboard,
                            "Enter Bug Description: ");
                    String priority = JOptionPane.showInputDialog(
                            dashboard,
                            "Enter Bug Priority(High / Medium / Low) :");       

                    if (title != null && !title.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(
                                dashboard,
                                "You entered: " + title);
                    }
                    else{
                        String safeTitle = title.replaceAll("[\\r\\n|]", " ");
                        String safeDescription = description.replaceAll("[\\r\\n|]", " ");
                        String filePath = new java.io.File("src").isDirectory() ? "src/bugs.txt" : "bugs.txt";

                        try(FileWriter writer = new FileWriter(filePath, true)){
                            writer.write("Title: " + safeTitle +
                                        " | Description: " + safeDescription +
                                        " | Priority: " + priority +
                                        " | Status: OPEN" +
                                        System.lineSeparator()     
                            );
                            JOptionPane.showMessageDialog(
                                dashboard,
                                "Bug saved successfully!\n\n" + 
                                "Title: " + title +
                                "\nPriority: " + priority + 
                                "\nStatus: OPEN"
                            );
                        }
                        catch (IOException ex){
                            JOptionPane.showMessageDialog(
                                dashboard,
                                "Error saving bug: " + ex.getMessage(),
                            "Save Error",
                        JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                });

                dashboardPanel.add(dashboardLabel);
                dashboardPanel.add(reportButton);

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