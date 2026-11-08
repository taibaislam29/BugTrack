
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.JButton;
import javax.swing.JPanel;

public class SwingTest {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("BugTrack");

            JLabel label = new JLabel(
                "Welcome to BugTrack!",
                JLabel.CENTER
            );

            JButton startButton = new JButton("Start BugTrack");
            startButton.addActionListener(e -> {
    JFrame dashboard = new JFrame("BugTrack Dashboard");

    JLabel dashboardLabel = new JLabel(
        "Welcome to BugTrack Dashboard!",
        JLabel.CENTER
    );

    dashboard.add(dashboardLabel);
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