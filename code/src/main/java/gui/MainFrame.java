package gui;

import javax.swing.*;

/** A minimal Swing example that opens an empty JFrame window. */
public class MainFrame {

  /**
   * Builds and displays the window.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(
        () -> {
          JFrame frame = new JFrame("Intro JFrame Example");
          frame.setMinimumSize(new java.awt.Dimension(500, 400));
          frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
          frame.pack();
          frame.setVisible(true);

          JPanel firstNamePanel = new JPanel();
          firstNamePanel.add(new JLabel("First name"));
          firstNamePanel.add(new JTextField("Enter here", 10));
          JButton submitButton = new JButton("Submit");
          firstNamePanel.add(submitButton);
          JPanel mainPanel = new JPanel();
          mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
          mainPanel.add(firstNamePanel);
          frame.add(mainPanel);
        });
  }
}
