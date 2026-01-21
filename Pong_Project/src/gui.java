import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

public class gui {

    public static void main(String[] args) {


        JFrame frame = new JFrame("Wasserpegel Messung");
        frame.setSize(250, 200);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        JLabel label = new JLabel("Wasserpegel in Metern eingeben:");
        label.setBounds(20, 20, 250, 25);
        frame.add(label);


        JTextField textField = new JTextField();
        textField.setBounds(20, 50, 150, 25);
        frame.add(textField);


        JButton button = new JButton("Prüfen");
        button.setBounds(20, 90, 100, 30);
        frame.add(button);


        button.addActionListener(e -> {
            double pegel = Double.parseDouble(textField.getText());

            if (pegel < 2.0) {
                JOptionPane.showMessageDialog(frame, "Wasserstand normal.");
            } else if (pegel <= 4.0) {
                JOptionPane.showMessageDialog(frame, "Wasserstand erhöht.");
            } else if (pegel >= 4.1) {
                JOptionPane.showMessageDialog(frame, "Hochwassergefahr!");
            }

        });

        frame.setVisible(true);
    }
}
