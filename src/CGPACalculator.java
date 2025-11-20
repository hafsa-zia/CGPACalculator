import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CGPACalculator {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CGPACalculator::createGUI);
    }

    private static void createGUI() {
        JFrame frame = new JFrame("CGPA Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 330);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("Simple CGPA Calculator", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        JTextField c1 = new JTextField();
        JTextField g1 = new JTextField();
        JTextField c2 = new JTextField();
        JTextField g2 = new JTextField();
        JTextField c3 = new JTextField();
        JTextField g3 = new JTextField();

        panel.add(new JLabel("Credit Hours 1:"));
        panel.add(c1);
        panel.add(new JLabel("Grade Points 1:"));
        panel.add(g1);

        panel.add(new JLabel("Credit Hours 2:"));
        panel.add(c2);
        panel.add(new JLabel("Grade Points 2:"));
        panel.add(g2);

        panel.add(new JLabel("Credit Hours 3:"));
        panel.add(c3);
        panel.add(new JLabel("Grade Points 3:"));
        panel.add(g3);

        frame.add(panel, BorderLayout.CENTER);

        JButton calcBtn = new JButton("Calculate CGPA");
        JLabel result = new JLabel("CGPA: ", SwingConstants.CENTER);
        result.setFont(new Font("Arial", Font.BOLD, 16));

        frame.add(calcBtn, BorderLayout.SOUTH);
        frame.add(result, BorderLayout.PAGE_END);

        calcBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    double ch1 = Double.parseDouble(c1.getText());
                    double gp1 = Double.parseDouble(g1.getText());

                    double ch2 = Double.parseDouble(c2.getText());
                    double gp2 = Double.parseDouble(g2.getText());

                    double ch3 = Double.parseDouble(c3.getText());
                    double gp3 = Double.parseDouble(g3.getText());

                    double totalCredits = ch1 + ch2 + ch3;
                    double weightedGP =
                            (ch1 * gp1) +
                            (ch2 * gp2) +
                            (ch3 * gp3);

                    double cgpa = weightedGP / totalCredits;

                    result.setText("CGPA: " + String.format("%.2f", cgpa));

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter valid numbers!",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.setVisible(true);
    }
}
