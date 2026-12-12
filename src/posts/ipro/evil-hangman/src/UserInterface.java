import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class UserInterface {

    public static void main(String[] args) {
        // Always build and update Swing UIs on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(UserInterface::createAndShowGui);
    }

    private static void createAndShowGui() {
        JFrame frame = new JFrame("Hangman");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(720, 360);
        frame.setLayout(new BorderLayout(10, 10));

        JLabel statusLabel = new JLabel("Welcome to Hangman.", SwingConstants.LEFT);
        frame.add(statusLabel, BorderLayout.NORTH);

        JButton clickButton = new JButton("Click Me");
        clickButton.addActionListener(e ->
                frame.setTitle("HAL")
        );

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(clickButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true);
    }
}