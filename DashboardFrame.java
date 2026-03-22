import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * DashboardFrame: The central hub of the Small Trader system.
 * It provides navigation to all other modules.
 */
public class DashboardFrame extends JFrame {
    private AppData data;

    public DashboardFrame(AppData data) {
        this.data = data;

        // Use UIHelper to apply consistent modern styling
        UIHelper.styleFrame(this, "Business Dashboard", 650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main Container
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Welcome Message
        JLabel welcomeLbl = new JLabel("Welcome to Your Inventory Tracker", SwingConstants.CENTER);
        welcomeLbl.setFont(new Font("SansSerif", Font.BOLD, 22));
        welcomeLbl.setForeground(UIHelper.HEADER_BG);
        welcomeLbl.setBorder(new EmptyBorder(0, 0, 20, 0));
        mainPanel.add(welcomeLbl, BorderLayout.NORTH);

        // Grid of Module Buttons
        JPanel grid = new JPanel(new GridLayout(3, 2, 20, 20));
        grid.setBackground(Color.WHITE);

        // Define your modules
        String[] modules = {
                "Manage Products",
                "Record Sale",
                "Track Expenses",
                "Profit & Loss Report",
                "Low Stock Alerts",
                "Logout"
        };

        // Create and add buttons for each module
        for (String mod : modules) {
            JButton btn = UIHelper.createButton(mod);
            btn.setFont(new Font("SansSerif", Font.BOLD, 14));

            // Set specific colors for Logout to make it stand out
            if (mod.equals("Logout")) {
                btn.setBackground(new Color(180, 60, 60)); // Muted Red
            }

            btn.addActionListener(e -> handleNavigation(mod));
            grid.add(btn);
        }

        mainPanel.add(grid, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    /**
     * Handles opening the correct window based on button click.
     */
    private void handleNavigation(String module) {
        switch (module) {
            case "Manage Products":
                new ManageProductsFrame(data).setVisible(true);
                break;
            case "Record Sale":
                new RecordSaleFrame(data).setVisible(true);
                break;
            case "Track Expenses":
                new TrackExpensesFrame(data).setVisible(true);
                break;
            case "Profit & Loss Report":
                new ProfitLossFrame(data).setVisible(true);
                break;
            case "Low Stock Alerts":
                new LowStockFrame(data).setVisible(true);
                break;
            case "Logout":
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to log out?", "Logout", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    dispose();
                    new LoginFrame(data).setVisible(true);
                }
                break;
        }
    }
}
