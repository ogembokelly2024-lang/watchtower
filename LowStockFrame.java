import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LowStockFrame extends JFrame {
    private static final int LOW_STOCK_THRESHOLD = 10;
    private AppData data;
    private DefaultTableModel tableModel;

    public LowStockFrame(AppData data) {
        this.data = data;
        UIHelper.styleFrame(this, "Inventory Alerts", 500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(20, 20, 20, 20));

        // 1. Header Information
        JLabel infoLabel = new JLabel(
                "<html><b>Low Stock Warning:</b> Items with 10 units or less are shown below.</html>");
        infoLabel.setFont(UIHelper.LABEL_FONT);
        infoLabel.setForeground(new Color(100, 100, 100));
        content.add(infoLabel, BorderLayout.NORTH);

        // 2. Table Setup
        String[] cols = { "Product Name", "Buy Price", "Current Stock" };
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(35);
        table.getTableHeader().setBackground(UIHelper.HEADER_BG);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        // Custom Renderer to make the stock count RED and BOLD
        table.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isS, boolean hasF,
                    int row, int col) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isS, hasF, row, col);
                label.setForeground(new Color(200, 0, 0));
                label.setFont(label.getFont().deriveFont(Font.BOLD));
                label.setHorizontalAlignment(SwingConstants.CENTER);
                return label;
            }
        });

        loadLowStockData();

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        content.add(scroll, BorderLayout.CENTER);

        // 3. Footer Action
        JButton closeBtn = UIHelper.createSecondaryButton("Close Alerts");
        closeBtn.addActionListener(e -> dispose());

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(Color.WHITE);
        footer.add(closeBtn);
        content.add(footer, BorderLayout.SOUTH);

        add(content, BorderLayout.CENTER);
    }

    private void loadLowStockData() {
        tableModel.setRowCount(0);
        boolean found = false;

        for (String[] p : data.products) {
            try {
                int stock = Integer.parseInt(p[3]);
                if (stock <= LOW_STOCK_THRESHOLD) {
                    tableModel.addRow(new Object[] { p[0], "$" + p[1], p[3] });
                    found = true;
                }
            } catch (Exception ignored) {
            }
        }

        if (!found) {
            tableModel.addRow(new Object[] { "All stock levels healthy", "-", "-" });
        }
    }
}