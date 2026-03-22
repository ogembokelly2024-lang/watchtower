import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set a modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException e) {}

        SwingUtilities.invokeLater(() -> {
            // Initialize the shared data store
            AppData data = new AppData();
            // Start the application at the Login Screen
            new LoginFrame(data).setVisible(true);
        });
    }
}
