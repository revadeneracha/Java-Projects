package GUI_BASICS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Act17JavaEventNActionListener {

    public static void main(String[] args) {
        TrilCalculator law2 = new TrilCalculator();
        law2.calculation();
    }
}

class TrilCalculator {
    public JTextArea input1, input2, input3;
    public JTextArea activeInput; 
    
    public double A, B, C;
    public JTextArea output1a;

    public void calculation() {
        JFrame calculator = new JFrame();
        calculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        calculator.setSize(450, 500);
        calculator.setTitle("The Triangle's Law");

        ImageIcon logo = new ImageIcon("C:\\Users\\ASUS\\Downloads\\tr.jpg");
        calculator.setIconImage(logo.getImage());

        JPanel body = new JPanel();
        body.setLayout(new BorderLayout());
        body.setBackground(Color.DARK_GRAY);
        calculator.add(body);

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(new Color(173, 216, 230));

        body.setBorder(BorderFactory.createEmptyBorder(10, 25, 25, 25));

        JLabel welcome = new JLabel("Law of Sines and Cosines Calculator");
        welcome.setFont(new Font("Times New Roman", Font.BOLD, 25));
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT); // Centered horizontally
        top.add(welcome);

        JLabel disclaimer = new JLabel("Disclaimer: Input the given values according to what you've chosen.");
        disclaimer.setAlignmentX(Component.CENTER_ALIGNMENT);
        top.add(disclaimer);

        body.add(top, BorderLayout.NORTH);

        JPanel selector = new JPanel();
        selector.setLayout(new GridBagLayout());
        selector.setBackground(Color.LIGHT_GRAY);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.LINE_END;

        JLabel instruction = new JLabel("You're looking for: ");
        selector.add(instruction, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_START;

        Choice shapes = new Choice();
        shapes.add("Side");
        shapes.add("Angle");
        selector.add(shapes, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_END;

        JLabel instruction2 = new JLabel("The values given are: ");
        selector.add(instruction2, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_START;

        Choice formula = new Choice();
        formula.add("2 Sides 1 Angle");
        formula.add("2 Angles 1 Side");
        formula.add("3 Sides");
        selector.add(formula, gbc);

        top.add(selector, BorderLayout.CENTER);

        body.add(top, BorderLayout.NORTH);

        JPanel result = new JPanel();
        result.setLayout(new BorderLayout());

        JPanel input = new JPanel();
        input.setLayout(new GridLayout(6, 2, 10, 10));
        input.setBackground(Color.LIGHT_GRAY);

        JLabel extra1 = new JLabel(" ");
        input.add(extra1);

        JLabel extra2 = new JLabel(" ");
        input.add(extra2);

        JLabel input1Label = new JLabel("Enter the 1st value:");
        input1Label.setHorizontalAlignment(JLabel.RIGHT);
        input1 = createInputArea();
        input.add(input1Label);
        input.add(input1);

        JLabel input2Label = new JLabel("Enter the 2nd value:");
        input2Label.setHorizontalAlignment(JLabel.RIGHT);
        input2 = createInputArea();
        input.add(input2Label);
        input.add(input2);

        JLabel input3Label = new JLabel("Enter the 3rd value:");
        input3Label.setHorizontalAlignment(JLabel.RIGHT);
        input3 = createInputArea();
        input.add(input3Label);
        input.add(input3);

        result.add(input, BorderLayout.NORTH);

        JPanel output = new JPanel();
        output.setLayout(new GridLayout(2, 2, 2, 2));
        output.setBackground(Color.LIGHT_GRAY);

        JLabel output1Label = new JLabel("Result: ");
        output1Label.setHorizontalAlignment(JLabel.RIGHT);
        output1a = new JTextArea();
        output1a.setEditable(false);
        output.add(output1Label);
        output.add(output1a);
        JLabel extra3 = new JLabel(" ");
        output.add(extra3);

        result.add(output, BorderLayout.CENTER);

        body.add(result, BorderLayout.CENTER);

        JPanel numbercontainer = new JPanel();
        numbercontainer.setLayout(new GridLayout(4, 6, 5, 5));
        numbercontainer.setBackground(Color.DARK_GRAY);

        JButton one = new JButton("1");
        JButton two = new JButton("2");
        JButton three = new JButton("3");
        JButton four = new JButton("4");
        JButton five = new JButton("5");
        JButton six = new JButton("6");
        JButton seven = new JButton("7");
        JButton eight = new JButton("8");
        JButton nine = new JButton("9");
        JButton zero = new JButton("0");
        JButton erase = new JButton("Del");
        JButton ac = new JButton("AC");
        JButton prev = new JButton("⬅");
        JButton next = new JButton("➡");
        JButton ok = new JButton("✔");
        JButton period = new JButton(".");

        one.setBackground(new Color(173, 216, 230));
        two.setBackground(new Color(173, 216, 230));
        three.setBackground(new Color(173, 216, 230));
        four.setBackground(new Color(173, 216, 230));
        five.setBackground(new Color(173, 216, 230));
        six.setBackground(new Color(173, 216, 230));
        seven.setBackground(new Color(173, 216, 230));
        eight.setBackground(new Color(173, 216, 230));
        nine.setBackground(new Color(173, 216, 230));
        zero.setBackground(new Color(173, 216, 230));
        period.setBackground(new Color(173, 216, 230));

        prev.setBackground(new Color(255, 165, 0));
        next.setBackground(new Color(255, 165, 0));
        ok.setBackground(new Color(255, 165, 0));
        erase.setBackground(new Color(255, 165, 0));
        ac.setBackground(new Color(255, 165, 0));

        numbercontainer.add(prev);
        numbercontainer.add(next);        
        numbercontainer.add(erase);        
        numbercontainer.add(ac);
        numbercontainer.add(seven);
        numbercontainer.add(eight);
        numbercontainer.add(nine);
        numbercontainer.add(period);
        numbercontainer.add(four);
        numbercontainer.add(five);
        numbercontainer.add(six);
        numbercontainer.add(zero);
        numbercontainer.add(one);
        numbercontainer.add(two);
        numbercontainer.add(three);
        numbercontainer.add(ok);

        erase.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (activeInput != null) {
                    String text = activeInput.getText();
                    if (!text.isEmpty()) {
                        activeInput.setText(text.substring(0, text.length() - 1));
                    }
                }
            }
        });
        
        ac.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                input1.setText("");
                input2.setText("");
                input3.setText("");
            }
        });

        prev.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (activeInput != null) {
                    activeInput.transferFocusBackward();
                }
            }
        });

        next.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (activeInput != null) {
                    activeInput.transferFocus();
                }
            }
        });

        period.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (activeInput != null && !activeInput.getText().contains(".")) {
                    activeInput.append(".");
                }
            }
        });

        ActionListener numberButtonListener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (activeInput != null) {
                    activeInput.append(((JButton) e.getSource()).getText());
                }
            }
        };

        zero.addActionListener(numberButtonListener);
        one.addActionListener(numberButtonListener);
        two.addActionListener(numberButtonListener);
        three.addActionListener(numberButtonListener);
        four.addActionListener(numberButtonListener);
        five.addActionListener(numberButtonListener);
        six.addActionListener(numberButtonListener);
        seven.addActionListener(numberButtonListener);
        eight.addActionListener(numberButtonListener);
        nine.addActionListener(numberButtonListener);

        body.add(numbercontainer, BorderLayout.SOUTH);

        calculator.add(top, BorderLayout.NORTH);
        calculator.add(body, BorderLayout.CENTER);

        ok.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selected = shapes.getSelectedItem();
                switch (selected) {
                    case "Side":
                    {
                        String options = formula.getSelectedItem();
                        switch (options) {
                            case "2 Sides 1 Angle":
                            {
                                calculateS2S1A();  
                            }
                            break;
                            case "2 Angles 1 Side": 
                            {
                            	calculateS2A1S();  
                            } 
                            break;
                            case "3 Sides": 
                            {
                            	calculateS3S();  
                            } 
                            break;
                        }
                    }
                        break;
                    case "Angle":
                    {
                        String options = formula.getSelectedItem();
                        switch (options) {
                            case "2 Sides 1 Angle":
                            {
                                calculateA2S1A();  
                            }
                            break;
                            case "2 Angles 1 Side": 
                            {
                            	calculateA2A1S();  
                            } 
                            break;
                            case "3 Sides": 
                            {
                            	calculateA3S();  
                            } 
                            break;
                        }
                    }
                }
            }
        });

        calculator.setVisible(true);
    }

    public JTextArea createInputArea() {
        JTextArea area = new JTextArea();
        area.addFocusListener(new FocusListener() {
            public void focusGained(FocusEvent e) {
                activeInput = area;
            }

            public void focusLost(FocusEvent e) {}
        });
        return area;
    }

    public void calculateS2S1A() {
        A = Double.parseDouble(input1.getText());
        B = Double.parseDouble(input2.getText());
        C = Double.parseDouble(input3.getText());

        double angle_1 = Math.cos(Math.toRadians(C));
        double half_cosines = (Math.pow(A, 2) + Math.pow(B, 2)) - ((2 * A * B) * angle_1);
        double cosines = Math.sqrt(half_cosines);

        output1a.setText("Side: (" + cosines + ")");
    }
    
    public void calculateS2A1S() {
        A = Double.parseDouble(input1.getText());
        B = Double.parseDouble(input2.getText());
        C = Double.parseDouble(input3.getText());

        double angle_1 = (Math.sin(Math.toRadians(A)));
    	double angle_2 = (Math.sin(Math.toRadians(B)));
    	double sines = (C / angle_1)*angle_2;

        output1a.setText("Side: (" + sines + ")");
    }
    
    public void calculateS3S() {
        output1a.setText("Side: All sides are given, so why?");
    }
    
    public void calculateA2S1A() {
        A = Double.parseDouble(input1.getText());
        B = Double.parseDouble(input2.getText());
        C = Double.parseDouble(input3.getText());

        double angle_1 = (Math.sin(Math.toRadians(C)));
    	double half_ang = (angle_1 / B)*A;
    	double sines = Math.toDegrees(Math.asin(half_ang));

        output1a.setText("Side: (" + sines + ")");
    }
    
    public void calculateA2A1S() {
    	
    	output1a.setText("Angle: Not Applicable.");  
    }
    
    public void calculateA3S() {
    	
    	A = Double.parseDouble(input1.getText());
        B = Double.parseDouble(input2.getText());
        C = Double.parseDouble(input3.getText());
        double half_cosines1 = (Math.pow(A, 2) + Math.pow(B, 2) - Math.pow(C, 2))/ (2 * A * B);
    	double cosines1 = Math.toDegrees(Math.acos(half_cosines1));

        output1a.setText("Side: ("+ cosines1 + ")");
    }
}