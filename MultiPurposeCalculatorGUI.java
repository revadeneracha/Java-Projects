package GUI_BASICS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MultiPurposeCalculatorGUI {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Multi-Purpose Calculator");
        frame.setSize(700, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel headerLabel = new JLabel("Algebra | Trigonometry | Geometry | Calculus Calculator", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(headerLabel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Algebra Tab
        tabbedPane.add("Algebra", createCategoryPanel("Algebra", new String[]{
                "Solve Linear Equation", "Factor Expression", "Quadratic Formula"
        }));

        // Trigonometry Tab
        tabbedPane.add("Trigonometry", createCategoryPanel("Trigonometry", new String[]{
                "Sin", "Cos", "Tan"
        }));

        // Geometry Tab
        tabbedPane.add("Geometry", createCategoryPanel("Geometry", new String[]{
                "Area of Cube", "Perimeter of Rectangle", "Volume of Cube"
        }));

        // Calculus Tab
        tabbedPane.add("Calculus", createCategoryPanel("Calculus", new String[]{
                "Derivative", "Limit", "Integral"
        }));

        frame.add(tabbedPane, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // Reusable panel creator for each category
    private static JPanel createCategoryPanel(String title, String[] buttonLabels) {
        JPanel categoryPanel = new JPanel(new BorderLayout());
        categoryPanel.setBackground(Color.PINK);

        JLabel titleLabel = new JLabel(title + " Operations", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        categoryPanel.add(titleLabel, BorderLayout.NORTH);

        // Updated to show buttons in a single row (1 row, 3 columns)
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBackground(Color.PINK);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            buttonPanel.add(button);
        }

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBackground(Color.PINK);
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel inputLabel = new JLabel("Input Expression:");
        inputLabel.setFont(new Font("Arial", Font.BOLD, 14));
        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        inputPanel.add(inputLabel, BorderLayout.NORTH);
        inputPanel.add(inputField, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.PINK);

        centerPanel.add(buttonPanel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(inputPanel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(createCalculatorPanel());

        categoryPanel.add(centerPanel, BorderLayout.CENTER);

        return categoryPanel;
    }

    // Simple calculator UI reused across panels
    private static JPanel createCalculatorPanel() {
        JPanel calculatorPanel = new JPanel(new BorderLayout());
        calculatorPanel.setBackground(Color.PINK);

        JTextField displayField = new JTextField();
        displayField.setEditable(false);
        displayField.setFont(new Font("Arial", Font.BOLD, 18));
        calculatorPanel.add(displayField, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        buttonPanel.setBackground(Color.PINK);
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.addActionListener(new CalculatorButtonListener(displayField));
            buttonPanel.add(btn);
        }

        calculatorPanel.add(buttonPanel, BorderLayout.CENTER);
        return calculatorPanel;
    }

    // Handles calculator button logic
    private static class CalculatorButtonListener implements ActionListener {
        private final JTextField display;
        private String currentInput = "";
        private double firstOperand = 0;
        private String operator = "";

        public CalculatorButtonListener(JTextField displayField) {
            this.display = displayField;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String input = e.getActionCommand();

            if ("0123456789".contains(input)) {
                currentInput += input;
                display.setText(currentInput);
            } else if ("+-*/".contains(input)) {
                operator = input;
                if (!currentInput.isEmpty()) {
                    firstOperand = Double.parseDouble(currentInput);
                    currentInput = "";
                }
            } else if (input.equals("=")) {
                if (!currentInput.isEmpty()) {
                    double secondOperand = Double.parseDouble(currentInput);
                    double result = switch (operator) {
                        case "+" -> firstOperand + secondOperand;
                        case "-" -> firstOperand - secondOperand;
                        case "*" -> firstOperand * secondOperand;
                        case "/" -> (secondOperand != 0) ? firstOperand / secondOperand : 0;
                        default -> 0;
                    };
                    display.setText(String.valueOf(result));
                    currentInput = String.valueOf(result);
                }
            } else if (input.equals("C")) {
                currentInput = "";
                operator = "";
                firstOperand = 0;
                display.setText("");
            }
        }
    }
}
