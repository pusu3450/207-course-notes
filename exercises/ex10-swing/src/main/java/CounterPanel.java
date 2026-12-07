import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class CounterPanel extends JPanel {

  private int count = 0;
  private final JButton button = new JButton("Click me");
  private final JLabel label = new JLabel("Count: 0");

  public CounterPanel() {
    add(label);
    add(button);
    button.addActionListener(event -> {
      count++;
      label.setText("Count: " + count);
    });
  }

  public JButton getButton() {
    return button;
  }

  public JLabel getLabel() {
    return label;
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Counter");
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.setContentPane(new CounterPanel());
          frame.pack();
          frame.setVisible(true);
        });
  }
}
