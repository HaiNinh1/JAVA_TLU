import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Launch the customer management application
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CustomerManagementGUI().setVisible(true);
            }
        });
    }
}