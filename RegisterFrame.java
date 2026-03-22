import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame(AppData data) {
        UIHelper.styleFrame(this, "Join Small Trader", 450, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        center.setBorder(new EmptyBorder(20, 40, 20, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Title
        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setForeground(UIHelper.HEADER_BG);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        center.add(title, gbc);

        // Input Fields
        JTextField nameField = UIHelper.createTextField(18);
        JTextField emailField = UIHelper.createTextField(18);
        JPasswordField passField = UIHelper.createPasswordField(18);
        JTextField dobField = UIHelper.createTextField(18);
        dobField.setText("DD/MM/YYYY");
        JTextField contactField = UIHelper.createTextField(18);

        gbc.gridwidth = 1;
        addFormRow(center, gbc, 1, "Full Name:", nameField);
        addFormRow(center, gbc, 2, "Email:", emailField);
        addFormRow(center, gbc, 3, "Password:", passField);
        addFormRow(center, gbc, 4, "Date of Birth:", dobField);
        addFormRow(center, gbc, 5, "Contact No:", contactField);

        // Modern Robot Verification
        JCheckBox robotCheck = new JCheckBox("I'm not a robot");
        robotCheck.setBackground(new Color(245, 245, 245));
        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        center.add(robotCheck, gbc);

        JButton regBtn = UIHelper.createButton("Register Now");
        gbc.gridy = 7;
        center.add(regBtn, gbc);

        add(center, BorderLayout.CENTER);

        regBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String contact = contactField.getText().trim();

            // VALIDATION
            if (!name.matches("^[a-zA-Z\\s]+$")) {
                JOptionPane.showMessageDialog(this, "Name must contain only letters.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!contact.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Contact must be numbers only.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!robotCheck.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please verify you are not a robot.", "Verification", JOptionPane.WARNING_MESSAGE);
                return;
            }

            data.users.add(new String[]{name, emailField.getText(), new String(passField.getPassword())});
            JOptionPane.showMessageDialog(this, "Success! You can now login.");
            dispose();
        });
    }

    private void addFormRow(JPanel p, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridy = row; gbc.gridx = 0; p.add(UIHelper.createLabel(label), gbc);
        gbc.gridx = 1; p.add(field, gbc);
    }
}