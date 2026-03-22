import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class RecordSaleFrame extends JFrame {
    private final AppData data;
    private final JComboBox<String> productBox;
    private final JTextField qtyField;
    private final JTextField priceField;
    private final JTextField totalField;

    public RecordSaleFrame(AppData data) {
        this.data = data;
        UIHelper.styleFrame(this, "Record New Sale", 450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        center.setBorder(new EmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Product Selection
        productBox = new JComboBox<>();
        for (String[] p : data.products) {
            productBox.addItem(p[0]);
        }

        // 2. Input Fields
        priceField = UIHelper.createTextField(15);
        priceField.setEditable(false); // Managed by selection
        priceField.setBackground(new Color(245, 245, 245));
        
        qtyField = UIHelper.createTextField(15);
        
        totalField = UIHelper.createTextField(15);
        totalField.setEditable(false);
        totalField.setBackground(new Color(230, 240, 250));
        totalField.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Layout rows
        addRow(center, gbc, 0, "Select Product:", productBox);
        addRow(center, gbc, 1, "Unit Price ($):", priceField);
        addRow(center, gbc, 2, "Quantity:", qtyField);
        addRow(center, gbc, 3, "Total Amount:", totalField);

        // 3. Logic: Update price when product changes
        productBox.addActionListener(e -> updatePrice());
        updatePrice(); // Initialize first item

        // 4. Logic: Auto-calculate total on typing
        qtyField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                calculateTotal();
            }
        });

        // 5. Save Button
        JButton saveBtn = UIHelper.createButton("Complete Sale");
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        center.add(saveBtn, gbc);

        add(center, BorderLayout.CENTER);

        saveBtn.addActionListener(e -> processSale());
    }

    private void updatePrice() {
        int idx = productBox.getSelectedIndex();
        if (idx != -1) {
            priceField.setText(data.products.get(idx)[2]); // Get Sell Price
            calculateTotal();
        }
    }

    private void calculateTotal() {
        try {
            double price = Double.parseDouble(priceField.getText());
            int qty = Integer.parseInt(qtyField.getText());
            totalField.setText(String.format("%.2f", price * qty));
        } catch (NumberFormatException e) {
            totalField.setText("0.00");
        }
    }

    private void processSale() {
        int idx = productBox.getSelectedIndex();
        if (idx == -1) return;

        String[] product = data.products.get(idx);
        String qtyStr = qtyField.getText();

        try {
            int qtyToSell = Integer.parseInt(qtyStr);
            int currentStock = Integer.parseInt(product[3]);

            if (qtyToSell <= 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be greater than zero.");
                return;
            }

            if (qtyToSell > currentStock) {
                JOptionPane.showMessageDialog(this, "Insufficient Stock! Only " + currentStock + " left.", "Stock Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 1. Update Inventory Stock
            product[3] = String.valueOf(currentStock - qtyToSell);

            // 2. Record to Sales List
            data.sales.add(new String[]{
                product[0], 
                qtyStr, 
                totalField.getText()
            });

            JOptionPane.showMessageDialog(this, "Sale Recorded Successfully!");
            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric quantity.");
        }
    }

    private void addRow(JPanel p, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridy = row; gbc.gridx = 0; gbc.gridwidth = 1;
        p.add(UIHelper.createLabel(label), gbc);
        gbc.gridx = 1;
        p.add(field, gbc);
    }
}