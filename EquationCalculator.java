package GUI_BASICS;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.*;
import java.awt.event.*;

public class EquationCalculator {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CramerCalculator().createAndShowGUI();
        });
    }
}

class CramerCalculator extends JFrame {
    private JTextField[][] inputFields = new JTextField[3][4];
    private JTextArea outputArea;
    private JTextComponent activeInputField; 

    public CramerCalculator() {
       
        ImageIcon icon = new ImageIcon("C:\\Users\\USER\\Downloads\\4872235.png");
        Image image = icon.getImage();
        setIconImage(image);
    }

    public void createAndShowGUI() {
        setTitle("Cramer's Rule Calculator");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(230, 230, 230)); 

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new GridLayout(4, 4));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Coefficients"));
        inputPanel.setBackground(new Color(210, 210, 210)); 

     
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                inputFields[i][j] = new JTextField(5);
                inputFields[i][j].addFocusListener(new FocusListener() {
                    public void focusGained(FocusEvent e) {
                        e.getComponent().setBackground(Color.YELLOW);
                        activeInputField = (JTextComponent) e.getComponent(); 
                    }

                    public void focusLost(FocusEvent e) {
                        e.getComponent().setBackground(Color.WHITE);
                    }
                });
                inputPanel.add(inputFields[i][j]);
            }
        }

        // Row labels
        JLabel labelX1 = new JLabel("x1");
        JLabel labelX2 = new JLabel("x2");
        JLabel labelX3 = new JLabel("x3");
        JLabel labelConst = new JLabel("Const");

     
        labelX1.setForeground(Color.BLACK);
        labelX2.setForeground(Color.BLACK);
        labelX3.setForeground(Color.BLACK);
        labelConst.setForeground(Color.BLACK);

        inputPanel.add(labelX1);
        inputPanel.add(labelX2);
        inputPanel.add(labelX3);
        inputPanel.add(labelConst);
        //ADDING INPUT PANEL
        add(inputPanel, BorderLayout.CENTER);

        //TO CREATE BUTTON PANELS
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setBackground(new Color(210, 210, 210));

        JButton clearButton = new JButton("Clear");
        JButton showMatrixButton = new JButton("Show Matrix");
        JButton showVariablesButton = new JButton("Show Variables");

        // CUSTOMIZED BUTTON
        customizeButton(clearButton);
        customizeButton(showMatrixButton);
        customizeButton(showVariablesButton);

        buttonsPanel.add(clearButton);
        buttonsPanel.add(showMatrixButton);
        buttonsPanel.add(showVariablesButton);

        // ADDING BUTTONS TO THE PANEL
        add(buttonsPanel, BorderLayout.SOUTH);

        // OUTPUT AREA
        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.NORTH);

        // BUTTON ACTIONS
        clearButton.addActionListener(new ClearAction());
        showMatrixButton.addActionListener(new ShowMatrixAction());
        showVariablesButton.addActionListener(new ShowVariablesAction());

        // NUMBER BUTTONS
        JPanel numberButtonsPanel = new JPanel(new GridLayout(5, 3));
        numberButtonsPanel.setBackground(new Color(210, 210, 210)); 
        String[] numbers = {"7", "8", "9", "4", "5", "6", "1", "2", "3", "0", ".", "Del", "+", "-"};

        for (String number : numbers) {
            JButton button = new JButton(number);
            customizeButton(button);
            button.addActionListener(new NumberButtonListener());
            numberButtonsPanel.add(button);
        }

       //ADDING OF NUMBER BUTTONS
        add(numberButtonsPanel, BorderLayout.EAST);

        setVisible(true);
    }

    private void customizeButton(JButton button) {
        button.setBackground(new Color(40, 120, 230)); 
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
    }

    private class ClearAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    inputFields[i][j].setText("");
                }
            }
            outputArea.setText("");
        }
    }

    private class NumberButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = ((JButton) e.getSource()).getText();
            if (activeInputField != null) { 
                if (command.equals("Del")) {
              
                    String text = activeInputField.getText();
                    if (!text.isEmpty()) {
                        activeInputField.setText(text.substring(0, text.length() - 1));
                    }
                } else if (command.equals("+")) {
                   
                    String text = activeInputField.getText();
                    if (!text.isEmpty() && text.startsWith("-")) {
                        activeInputField.setText(text.substring(1));
                    }
                } else if (command.equals("-")) {
                   
                    String text = activeInputField.getText();
                    if (!text.isEmpty() && !text.startsWith("-")) {
                        activeInputField.setText("-" + text); 
                    }
                } else {
                   
                    activeInputField.replaceSelection(command);
                }
            } else {
                JOptionPane.showMessageDialog(CramerCalculator.this, "Please focus on a text field to enter values.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private class ShowMatrixAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (isValidInput()) {
                float[][] matrix = getInputMatrix();
                StringBuilder matrixText = new StringBuilder("Matrix:\n");
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        matrixText.append(String.format("%10.2f", matrix[i][j]));
                    }
                    matrixText.append("\n");
                }
                outputArea.setText(matrixText.toString());
            } else {
                JOptionPane.showMessageDialog(CramerCalculator.this, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
      //INVALID INPUT
        private boolean isValidInput() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    String inputText = inputFields[i][j].getText();
                    if (inputText.isEmpty()) {
                        return false; 
                    }
                    for (char c : inputText.toCharArray()) {
                        if (!Character.isDigit(c) && c != '.' && c != '-') {
                            return false; 
                        }
                    }
                }
            }
            return true;
        }
    }

    private class ShowVariablesAction implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (isValidInput()) {
                float[][] matrix = getInputMatrix();
                float determinant = calculateDeterminant(matrix);
                if (determinant == 0) {
                    outputArea.setText("The system of equations does not have a unique solution because the determinant is zero.");
                    return;
                }

                float[] constants = getInputConstants();
                float[] solutions = solveUsingCramersRule(matrix, constants, determinant);
                outputArea.setText(String.format("x1 = %.2f\nx2 = %.2f\nx3 = %.2f", solutions[0], solutions[1], solutions[2]));
            } else {
                JOptionPane.showMessageDialog(CramerCalculator.this, "Please enter valid numeric values.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        //INVALID INPUT
        private boolean isValidInput() {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    String inputText = inputFields[i][j].getText();
                    if (inputText.isEmpty()) {
                        return false; 
                    }
                    for (char c : inputText.toCharArray()) {
                        if (!Character.isDigit(c) && c != '.' && c != '-') {
                            return false; 
                        }
                    }
                }
            }
            return true;
        }
    }

    private float[][] getInputMatrix() {
        float[][] matrix = new float[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = Float.parseFloat(inputFields[i][j].getText());
            }
        }
        return matrix;
    }

    private float[] getInputConstants() {
        float[] constants = new float[3];
        for (int i = 0; i < 3; i++) {
            constants[i] = Float.parseFloat(inputFields[i][3].getText());
        }
        return constants;
    }

    private float calculateDeterminant(float[][] matrix) {
        return matrix[0][0] * (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1])
                - matrix[0][1] * (matrix[1][0] * matrix[2][2] - matrix[1][2] * matrix[2][0])
                + matrix[0][2] * (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0]);
    }

    private float[] solveUsingCramersRule(float[][] matrix, float[] constants, float determinant) {
        float[] solutions = new float[3];

        float[][] tempMatrix = new float[3][3];

        // SOLVE FOR X1
        for (int i = 0; i < 3; i++) {
            System.arraycopy(matrix[i], 0, tempMatrix[i], 0, 3);
            tempMatrix[i][0] = constants[i];
        }
        solutions[0] = calculateDeterminant(tempMatrix) / determinant;

        // SOLVE FOR X2
        for (int i = 0; i < 3; i++) {
            System.arraycopy(matrix[i], 0, tempMatrix[i], 0, 3);
            tempMatrix[i][1] = constants[i];
        }
        solutions[1] = calculateDeterminant(tempMatrix) / determinant;

        // SOLVE FOR X3
        for (int i = 0; i < 3; i++) {
            System.arraycopy(matrix[i], 0, tempMatrix[i], 0, 3);
            tempMatrix[i][2] = constants[i];
        }
        solutions[2] = calculateDeterminant(tempMatrix) / determinant;

        return solutions;
    }
}

