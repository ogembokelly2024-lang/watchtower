import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ManageProductsFrame extends JFrame {
    private AppData data;
    private DefaultTableModel tableModel;
    private JTable table;

    public ManageProductsFrame(AppData data) {
        this.data = data;
        UIHelper.styleFrame(this, "Inventory Management", 700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 1. Table Setup
        String[] cols = {"Product Name", "Buy Price", "Sell Price", "Current Stock"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        
        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setBackground(UIHelper.HEADER_BG);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        
        loadTableData();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        // 2. Control Panel (Bottom)
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        controlPanel.setBackground(new Color(245, 245, 245));
        controlPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

        JButton addBtn = UIHelper.createButton("Add Product");
        JButton editBtn = UIHelper.createSecondaryButton("Edit Selected");
        JButton delBtn = UIHelper.createSecondaryButton("Delete Product");
        
        // Style the delete button specifically
        delBtn.setForeground(new Color(180, 0, 0));

        controlPanel.add(addBtn);
        controlPanel.add(editBtn);
        controlPanel.add(delBtn);

        add(scroll, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---

        addBtn.addActionListener(e -> showProductDialog(null));

        editBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a product to edit.");
                return;
            }
            showProductDialog(data.products.get(row));
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this product?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    data.products.remove(row);
                    loadTableData();
                }
            }
        });
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        for (String[] p : data.products) {
            tableModel.addRow(p);
        }
    }

    private void showProductDialog(String[] existing) {
        JDialog dlg = new JDialog(this, existing == null ? "New Product" : "Edit Product", true);
        dlg.setSize(350, 350);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField nameF = UIHelper.createTextField(15);
        JTextField buyF = UIHelper.createTextField(15);
        JTextField sellF = UIHelper.createTextField(15);
        JTextField stockF = UIHelper.createTextField(15);

        if (existing != null) {
            nameF.setText(existing[0]);
            buyF.setText(existing[1]);
            sellF.setText(existing[2]);
            stockF.setText(existing[3]);
        }

        addRow(dlg, gbc, 0, "Name:", nameF);
        addRow(dlg, gbc, 1, "Buy Price:", buyF);
        addRow(dlg, gbc, 2, "Sell Price:", sellF);
        addRow(dlg, gbc, 3, "Stock Qty:", stockF);

        JButton save = UIHelper.createButton("Confirm");
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        dlg.add(save, gbc);

        save.addActionListener(e -> {
            try {
                // Validation: Ensure prices and stock are numbers
                Double.parseDouble(buyF.getText());
                Double.parseDouble(sellF.getText());
                Integer.parseInt(stockF.getText());

                String[] product = { nameF.getText(), buyF.getText(), sellF.getText(), stockF.getText() };
                
                if (existing == null) {
                    data.products.add(product);
                } else {
                    int idx = data.products.indexOf(existing);
                    data.products.set(idx, product);
                }
                
                loadTableData();
                dlg.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dlg, "Please enter valid numbers for prices and stock.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dlg.setVisible(true);
    }

    private void addRow(JDialog d, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridy = row; gbc.gridx = 0; gbc.gridwidth = 1;
        d.add(UIHelper.createLabel(label), gbc);
        gbc.gridx = 1;
        d.add(field, gbc);
    }
}