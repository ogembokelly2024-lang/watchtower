import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private AppData data;

    public LoginFrame(AppData data) {
        this.data = data;
        // Using the same sizing and styling as your Register code
        UIHelper.styleFrame(this, "Small Trader Login", 450, 480);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(Color.WHITE);
        center.setBorder(new EmptyBorder(30, 40, 30, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 5, 10, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Modern Header
        JLabel title = new JLabel("Welcome Back", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        title.setForeground(UIHelper.HEADER_BG);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        center.add(title, gbc);

        gbc.gridwidth = 1;

        // Fields
        JTextField emailField = UIHelper.createTextField(18);
        JPasswordField passField = UIHelper.createPasswordField(18);

        // Add Rows (Matching Register style)
        addRow(center, gbc, 1, "Email:", emailField);
        addRow(center, gbc, 2, "Password:", passField);

        // Modern "I'm not a robot" for Login too
        JCheckBox robotCheck = new JCheckBox("I'm not a robot");
        robotCheck.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        center.add(robotCheck, gbc);

        // Login Button
        JButton loginBtn = UIHelper.createButton("Sign In");
        gbc.gridy = 4;
        center.add(loginBtn, gbc);

        // Link to Register
        JButton regLink = new JButton("New trader? Create an account");
        regLink.setForeground(UIHelper.LINK_COLOR);
        regLink.setBorderPainted(false);
        regLink.setContentAreaFilled(false);
        gbc.gridy = 5;
        center.add(regLink, gbc);

        add(center, BorderLayout.CENTER);

        // --- LOGIN LOGIC ---
        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String pass = new String(passField.getPassword());

            // 1. Robot Check
            if (!robotCheck.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please confirm you are not a robot.", "Security",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 2. Verification Logic (Searching the AppData users list)
            boolean success = false;
            for (String[] user : data.users) {
                if (user[1].equals(email)) { // Check Email
                    if (user[2].equals(pass)) { // Check Password
                        success = true;
                        break;
                    } else {
                        // Display INCORRECT for wrong password
                        JOptionPane.showMessageDialog(this, "Incorrect password. Please try again.", "Auth Error",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                }
            }

            if (success) {
                new DashboardFrame(data).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "User email not found.", "Auth Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        regLink.addActionListener(e -> {
            new RegisterFrame(data).setVisible(true);
        });
    }

    private void addRow(JPanel p, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        p.add(UIHelper.createLabel(label), gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        p.add(field, gbc);
    }
}