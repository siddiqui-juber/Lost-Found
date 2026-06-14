import javax.swing.UIManager;

public class App {
    public static void main(String[] args) {
        // Apply native system Look & Feel for a modern native appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Could not set system Look and Feel: " + e.getMessage());
        }

        // Launch the application login screen
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
