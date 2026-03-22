import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ProfitLossFrame extends JFrame {
    private JLabel salesLbl, expLbl, profitLbl;

    public ProfitLossFrame(AppData data) {
        UIHelper.styleFrame(this, "Financial Report", 600, 450);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Handle exit manually

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(Color.WHITE);

        JPanel infoPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        infoPanel.setBackground(Color.WHITE);

        salesLbl = new JLabel("Total Sales: $0.00");
        expLbl = new JLabel("Total Expenses: $0.00");
        profitLbl = new JLabel("Net Profit: $0.00");
        profitLbl.setFont(new Font("SansSerif", Font.BOLD, 16));

        JButton genBtn = UIHelper.createButton("Generate Report");
        JButton exitBtn = UIHelper.createSecondaryButton("Exit Report");

        infoPanel.add(salesLbl);
        infoPanel.add(expLbl);
        infoPanel.add(profitLbl);
        infoPanel.add(genBtn);
        infoPanel.add(exitBtn);

        mainPanel.add(infoPanel, BorderLayout.CENTER);
        add(mainPanel);

        genBtn.addActionListener(e -> {
            double sTotal = data.sales.stream().mapToDouble(s -> Double.valueOf(s[2])).sum();
            double eTotal = data.expenses.stream().mapToDouble(ex -> Double.valueOf(ex[1])).sum();
            double net = sTotal - eTotal;

            salesLbl.setText(String.format("Total Sales: $%.2f", sTotal));
            expLbl.setText(String.format("Total Expenses: $%.2f", eTotal));
            profitLbl.setText(String.format("Net Profit: $%.2f", net));
            profitLbl.setForeground(net >= 0 ? new Color(0, 150, 0) : Color.RED);

            // Communication Box
            String msg = net >= 0 ? "Status: Profitable" : "Status: Loss Encountered";
            JOptionPane.showMessageDialog(this, "Financial Summary Generated!\n" + msg);
        });

        exitBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Exit the report generator?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) dispose();
        });
    }
}