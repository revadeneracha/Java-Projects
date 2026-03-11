package ACTIVITY;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PythagoreanCalculator {
    public static void main(String[] args) {
        new TriangleCalculator().createCalculator();
    }
}

class TriangleCalculator {
    private JTextArea inputA, inputB, output;
    private JTextArea activeInput;

    public void createCalculator() {
        JFrame frame = new JFrame("Pythagorean Theorem Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));
        frame.add(panel);

        JLabel labelA = new JLabel("Enter side A:");
        inputA = createInputArea();
        JLabel labelB = new JLabel("Enter side B:");
        inputB = createInputArea();
        JLabel labelResult = new JLabel("Hypotenuse (C):");
        output = new JTextArea();
        output.setEditable(false);

        JButton calculate = new JButton("Calculate");
        calculate.addActionListener(e -> calculateHypotenuse());

        JButton clear = new JButton("Clear");
        clear.addActionListener(e -> {
            inputA.setText("");
            inputB.setText("");
            output.setText("");
        });

        panel.add(labelA);
        panel.add(inputA);
        panel.add(labelB);
        panel.add(inputB);
        panel.add(labelResult);
        panel.add(output);
        panel.add(calculate);
        panel.add(clear);

        frame.setVisible(true);
    }

    private JTextArea createInputArea() {
        JTextArea area = new JTextArea();
        area.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                activeInput = area;
            }
        });
        return area;
    }

    private void calculateHypotenuse() {
        try {
            double a = Double.parseDouble(inputA.getText());
            double b = Double.parseDouble(inputB.getText());
            double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
            output.setText(String.format("%.2f", c));
        } catch (NumberFormatException e) {
            output.setText("Invalid input");
        }
    }
}
