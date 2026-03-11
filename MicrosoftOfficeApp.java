package ACTIVITY;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.*;

public class MicrosoftOfficeApp extends JFrame {

    private JTextArea textArea; // Declaring textArea as a class-level variable

    // Main Program
    public static void main(String[] args) {
        new MicrosoftOfficeApp();
    }

    public MicrosoftOfficeApp() {
        // Set the title of the window
        setTitle("ACTIVITY 15: IMAGES");

        // Set the Icon of the Title Window
        setIconImage(new ImageIcon("C:\\Users\\USER\\Downloads\\th.jpg").getImage());

        // Set the default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the layout manager
        setLayout(new BorderLayout());

        // Create the menu bar
        JMenuBar menuBar = new JMenuBar();

        // Create the "File" menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        // Add menu items with images to the "File" menu
        JMenuItem homeItem = new JMenuItem("Home");
        homeItem.setIcon(getScaledIcon("C:\\Users\\USER\\Downloads\\436659246_479553838065258_3939106839989310603_n.png"));
        homeItem.setMnemonic(KeyEvent.VK_H);
        homeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Implement functionality for the Home menu item here
                JOptionPane.showMessageDialog(MicrosoftOfficeApp.this, "You are now at Home.");
            }
        });

        JMenuItem newItem = new JMenuItem("New");
        newItem.setIcon(getScaledIcon("C:\\Users\\USER\\Downloads\\441129047_1241108477256594_6156545538786256032_n.png"));
        newItem.setMnemonic(KeyEvent.VK_N);
        newItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Implement functionality for the New menu item here
                JOptionPane.showMessageDialog(MicrosoftOfficeApp.this, "Creating a New Document.");
            }
        });

        JMenuItem openItem = new JMenuItem("Open");
        openItem.setIcon(getScaledIcon("C:\\Users\\USER\\Downloads\\441938307_2179596702394948_4267452528208306037_n.png"));
        openItem.setMnemonic(KeyEvent.VK_O);
        openItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Call the openFile() method when "Open" menu item is clicked
                openFile();
            }
        });

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setMnemonic(KeyEvent.VK_X);
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Implement functionality for the Exit menu item here
                int option = JOptionPane.showConfirmDialog(MicrosoftOfficeApp.this, "Are you sure you want to exit?");
                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        // Add menu items to the "File" menu
        fileMenu.add(homeItem);
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // Add the "File" menu to the menu bar
        menuBar.add(fileMenu);

        // Set the menu bar for the frame
        setJMenuBar(menuBar);

        // Create a text area with a scroll pane
        textArea = new JTextArea(); // Initialize textArea here
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Add the scroll pane to the center of the layout
        add(scrollPane, BorderLayout.CENTER);

        // Set the size of the window
        setSize(500, 300);

        // Make the window visible
        setVisible(true);
    }

    // To make the icon to resize/crop itself
    private ImageIcon getScaledIcon(String path) {
        ImageIcon originalIcon = new ImageIcon(path);
        Image scaledImage = originalIcon.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
        return new ImageIcon(scaledImage);
    }

    // Method to open a file and display its content in the text area
    private void openFile() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                // Read the content of the file and display it in the text area
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
                // Now, textArea is accessible here
                textArea.setText(content.toString());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
