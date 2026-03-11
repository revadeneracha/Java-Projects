package ACTIVITY;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.LineBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JTOGGLEBUTTON extends JFrame implements ActionListener {
    public static final long serialVersionUID = 1L;
    public JToggleButton redButton;
    public JToggleButton greenButton;
    public JToggleButton blueButton;
    public JPanel display;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JTOGGLEBUTTON toggleButton = new JTOGGLEBUTTON();
            toggleButton.toggleButton();
            toggleButton.setVisible(true);
        });
    }

    public void toggleButton() {
        redButton = new JToggleButton("Red");
        redButton.setActionCommand("red"); 
        redButton.addActionListener(this);

        greenButton = new JToggleButton("Green");
        greenButton.setActionCommand("green"); 
        greenButton.addActionListener(this);

        blueButton = new JToggleButton("Blue");
        blueButton.setActionCommand("blue"); 
        blueButton.addActionListener(this);

        display = new JPanel();
        display.setPreferredSize(new Dimension(150, 150));
        display.setBorder(LineBorder.createGrayLineBorder());
        display.setBackground(Color.black);

        createLayout(redButton, greenButton, blueButton, display);

        setTitle("JToggleButton");
        ImageIcon icon = new ImageIcon("C:\\Users\\USER\\Downloads\\5720464.png");
        setIconImage(icon.getImage());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void createLayout(JComponent... arg) {
        JPanel pane = (JPanel) getContentPane();
        GroupLayout gl = new GroupLayout(pane);
        pane.setLayout(gl);

        gl.setAutoCreateContainerGaps(true);
        gl.setAutoCreateGaps(true);

        gl.setHorizontalGroup(gl.createSequentialGroup()
            .addGroup(gl.createParallelGroup()
                .addComponent(arg[0])
                .addComponent(arg[1])
                .addComponent(arg[2]))
            .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED) 
            .addComponent(arg[3])
        );

        gl.setVerticalGroup(gl.createParallelGroup(GroupLayout.Alignment.CENTER)
            .addGroup(gl.createSequentialGroup()
                .addComponent(arg[0])
                .addComponent(arg[1])
                .addComponent(arg[2]))
            .addComponent(arg[3])
        );

        gl.linkSize(redButton, greenButton, blueButton);

        pane.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 

        pack();
    }

    public void actionPerformed(ActionEvent e) {
        Color color = display.getBackground();

        int red = color.getRed();
        int green = color.getGreen();
        int blue = color.getBlue();

        if (e.getActionCommand().equals("red")) {
            if (red == 0) {
                red = 255;
            } else {
                red = 0;
            }
        }

        if (e.getActionCommand().equals("green")) {
            if (green == 0) {
                green = 255;
            } else {
                green = 0;
            }
        }

        if (e.getActionCommand().equals("blue")) {
            if (blue == 0) {
                blue = 255;
            } else {
                blue = 0;
            }
        }

        Color setColor = new Color(red, green, blue);
        display.setBackground(setColor);
    }
}

