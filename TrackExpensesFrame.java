import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TrackExpensesFrame extends JFrame {
    private AppData data;
    private DefaultTableModel tableModel;
    private JTable table;

    public TrackExpensesFrame(AppData data) {
        this.data = data;
        UIHelper.styleFrame(this, "Expense Tracker", 600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 1. Table Setup
        String[] cols = {"Description", "Amount ($)", "Date"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        
        table = new JTable(tableModel);
        table.setRowHeight(30);
        table.getTableHeader().setBackground(UIHelper.HEADER_BG);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        
        loadExpenseData();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        // 2. Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        controlPanel.setBackground(new Color(245, 245, 245));
        controlPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

        JButton addBtn = UIHelper.createButton("Add Expense");
        JButton delBtn = UIHelper.createSecondaryButton("Delete Expense");
        delBtn.setForeground(new Color(180, 0, 0)); // Red text for delete

        controlPanel.add(addBtn);
        controlPanel.add(delBtn);

        add(scroll, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        // --- ACTIONS ---

        addBtn.addActionListener(e -> showAddExpenseDialog());

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this expense record?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    data.expenses.remove(row);
                    loadExpenseData();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an expense to delete.");
            }
        });
    }

    private void loadExpenseData() {
        tableModel.setRowCount(0);
        for (String[] ex : data.expenses) {
            tableModel.addRow(ex);
        }
    }

    private void showAddExpenseDialog() {
        JDialog dlg = new JDialog(this, "Record Expense", true);
        dlg.setSize(350, 250);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField descF = UIHelper.createTextField(15);
        JTextField amountF = UIHelper.createTextField(15);

        // Form Rows
        gbc.gridy = 0; gbc.gridx = 0; dlg.add(UIHelper.createLabel("Description:"), gbc);
        gbc.gridx = 1; dlg.add(descF, gbc);

        gbc.gridy = 1; gbc.gridx = 0; dlg.add(UIHelper.createLabel("Amount ($):"), gbc);
        gbc.gridx = 1; dlg.add(amountF, gbc);

        JButton save = UIHelper.createButton("Save Expense");
        gbc.gridy = 2; gbc.gridx = 0; gbc.gridwidth = 2;
        dlg.add(save, gbc);

        save.addActionListener(e -> {
            try {
                String desc = descF.getText().trim();
                double amount = Double.parseDouble(amountF.getText().trim());
                String date = new SimpleDateFormat("dd/MM/yyyy").format(new Date());

                if (desc.isEmpty()) throw new Exception("Description cannot be empty");

                data.expenses.add(new String[]{desc, String.format("%.2f", amount), date});
                loadExpenseData();
                dlg.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dlg, "Please enter a valid numeric amount.", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dlg, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dlg.setVisible(true);
    }
}