import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Exercise (Chapter 4: GUIs with Swing) — matching a layout.
 *
 * <p>The two labelled text fields are stacked vertically, with the "Submit" and
 * "Cancel" buttons centred in a row beneath them.
 *
 * <p>Relevant reading: 4.1 Creating and showing a window, 4.2 Java Swing visual
 * components.
 */
public class RegistrationForm {

    /**
     * Builds the form panel: two labelled fields stacked vertically, with the
     * buttons centred in a row beneath them.
     *
     * @return the form's root panel
     */
    public static JPanel buildForm() {
        JPanel fields = new JPanel(new GridLayout(2, 2, 5, 10));
        fields.add(new JLabel("First name:"));
        fields.add(new JTextField(12));
        fields.add(new JLabel("Last name:"));
        fields.add(new JTextField(12));

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonRow.add(new JButton("Submit"));
        buttonRow.add(new JButton("Cancel"));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(fields, BorderLayout.CENTER);
        panel.add(buttonRow, BorderLayout.SOUTH);
        return panel;
    }

    /** Shows the form in a window so you can compare it with the target picture. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> {
                    JFrame frame = new JFrame("Registration");
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setContentPane(buildForm());
                    frame.pack();
                    frame.setVisible(true);
                });
    }
}