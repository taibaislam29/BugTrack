import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class SwingTest {
     public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("BugTrack");

            JLabel label = new JLabel(
                "Welcome to BugTrack!",
                JLabel.CENTER
            );

            window.add(label);
            window.setSize(500, 300);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}

