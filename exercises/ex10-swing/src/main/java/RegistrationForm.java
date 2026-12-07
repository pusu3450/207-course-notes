import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class RegistrationForm {

  public static JPanel buildForm() {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

    JPanel firstNameRow = new JPanel();
    firstNameRow.add(new JLabel("First name:"));
    firstNameRow.add(new JTextField(12));
    panel.add(firstNameRow);

    JPanel lastNameRow = new JPanel();
    lastNameRow.add(new JLabel("Last name:"));
    lastNameRow.add(new JTextField(12));
    panel.add(lastNameRow);

    JPanel buttons = new JPanel();
    buttons.add(new JButton("Submit"));
    buttons.add(new JButton("Cancel"));
    panel.add(buttons);
    return panel;
  }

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
