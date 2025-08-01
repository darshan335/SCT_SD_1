
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TemperatureConverter {
    public static void main(String[] args) {
        JFrame frame = new JFrame("🌡️ Temperature Converter");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(6, 2, 10, 10));
        frame.getContentPane().setBackground(new Color(240, 248, 255)); // AliceBlue

        JLabel inputLabel = new JLabel("Enter Temperature:");
        JTextField inputField = new JTextField();

        JLabel fromLabel = new JLabel("From:");
        String[] scales = {"Celsius", "Fahrenheit", "Kelvin"};
        JComboBox<String> fromCombo = new JComboBox<>(scales);

        JLabel toLabel = new JLabel("To:");
        JComboBox<String> toCombo = new JComboBox<>(scales);

        JButton convertButton = new JButton("Convert");
        convertButton.setBackground(new Color(30, 144, 255));
        convertButton.setForeground(Color.WHITE);
        convertButton.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel resultLabel = new JLabel("Result: ");
        JLabel outputLabel = new JLabel("");

        convertButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double temp = Double.parseDouble(inputField.getText());
                    String from = (String) fromCombo.getSelectedItem();
                    String to = (String) toCombo.getSelectedItem();
                    double result = convertTemperature(temp, from, to);
                    outputLabel.setText(String.format("%.2f", result) + " " + to);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.add(inputLabel);
        frame.add(inputField);
        frame.add(fromLabel);
        frame.add(fromCombo);
        frame.add(toLabel);
        frame.add(toCombo);
        frame.add(convertButton);
        frame.add(new JLabel(""));
        frame.add(resultLabel);
        frame.add(outputLabel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static double convertTemperature(double temp, String from, String to) {
        if (from.equals(to)) return temp;
        switch (from) {
            case "Celsius":
                return to.equals("Fahrenheit") ? temp * 9/5 + 32 : temp + 273.15;
            case "Fahrenheit":
                return to.equals("Celsius") ? (temp - 32) * 5/9 : (temp - 32) * 5/9 + 273.15;
            case "Kelvin":
                return to.equals("Celsius") ? temp - 273.15 : (temp - 273.15) * 9/5 + 32;
            default:
                return temp;
        }
    }
}
