import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UIHelper {
    // Modern Professional Color Palette
    public static final Color HEADER_BG   = new Color(31, 88, 151); // Deep Professional Blue
    public static final Color HEADER_FG   = Color.WHITE;
    public static final Color BTN_BG      = new Color(31, 88, 151);
    public static final Color BTN_FG      = Color.WHITE;
    public static final Color LINK_COLOR  = new Color(41, 128, 185); // Lighter Blue for links
    
    // Consistent Typography
    public static final Font TITLE_FONT  = new Font("SansSerif", Font.BOLD, 18);
    public static final Font LABEL_FONT  = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font BTN_FONT    = new Font("SansSerif", Font.BOLD, 13);

    /**
     * Creates a standardized header for the frames.
     */
    public static JPanel createHeaderPanel(String title) {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        header.setBackground(HEADER_BG);
        
        JLabel lbl = new JLabel(title);
        lbl.setForeground(HEADER_FG);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        header.add(lbl);
        return header;
    }

    /**
     * Creates a primary styled button (Blue).
     */
    public static JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(BTN_BG);
        btn.setForeground(BTN_FG);
        btn.setFont(BTN_FONT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(150, 35));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * Creates a secondary styled button (Grey).
     */
    public static JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(230, 230, 230));
        btn.setForeground(Color.DARK_GRAY);
        btn.setFont(BTN_FONT);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JTextField createTextField(int cols) {
        JTextField tf = new JTextField(cols);
        tf.setFont(LABEL_FONT);
        tf.setPreferredSize(new Dimension(200, 30));
        return tf;
    }

    public static JPasswordField createPasswordField(int cols) {
        JPasswordField pf = new JPasswordField(cols);
        pf.setFont(LABEL_FONT);
        pf.setPreferredSize(new Dimension(200, 30));
        return pf;
    }

    public static JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(LABEL_FONT);
        return lbl;
    }

    /**
     * Standardizes the look, size, and position of any frame passed to it.
     */
    public static void styleFrame(JFrame frame, String headerTitle, int w, int h) {
        frame.setSize(w, h);
        frame.setLocationRelativeTo(null); // Centers the window
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(Color.WHITE);
        
        // Adds the blue header bar to every window automatically
        frame.add(createHeaderPanel(headerTitle), BorderLayout.NORTH);
    }
}