package ACTIVITY;

import javax.swing.*;
import javax.swing.text.Document;
import javax.swing.undo.UndoManager;
import javax.swing.event.UndoableEditListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.*;

public class Notepad extends JFrame implements ActionListener {

    // Class member declaration
    private JTextArea textArea;
    private UndoManager undoManager;

    // Main Program
    public static void main(String[] args) {
        new Notepad();
    }

    public Notepad() {
        // Set the title of the window
        setTitle("ACTIVITY 16: Menu and Submenu");

        // Set the Icon of the Title Window
        setIconImage(new ImageIcon("C:\\Users\\USER\\Downloads\\th (1).jpg").getImage());

        // Set the default close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the layout manager
        setLayout(new BorderLayout());

        // Create the menu bar
        JMenuBar menuBar = new JMenuBar();

        // Create the "File" menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        // Create the "Edit" menu
        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E);

        // Create the "View" menu
        JMenu viewMenu = new JMenu("View");
        viewMenu.setMnemonic(KeyEvent.VK_V);

        // Add menu items with images to the "File" menu
        JMenuItem newtab = createMenuItem("New tab", KeyEvent.VK_T);
        JMenuItem newwindow = createMenuItem("New window", KeyEvent.VK_W);
        JMenuItem openItem = createMenuItem("Open", KeyEvent.VK_O);
        JMenuItem saveItem = createMenuItem("Save", KeyEvent.VK_S);
        JMenuItem saveas = createMenuItem("Save as", KeyEvent.VK_A);
        JMenuItem saveall = createMenuItem("Save all", KeyEvent.VK_L);
        JMenuItem pagesetup = createMenuItem("Page setup", KeyEvent.VK_P);
        JMenuItem print = createMenuItem("Print", KeyEvent.VK_P);
        JMenuItem closetab = createMenuItem("Close tab", KeyEvent.VK_T);
        JMenuItem closewindow = createMenuItem("Close Window", KeyEvent.VK_W);
        JMenuItem exitItem = createMenuItem("Exit", KeyEvent.VK_X);

        // Add action listener to exit menu item
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        JMenuItem undo = createMenuItem("Undo", KeyEvent.VK_N);
        JMenuItem Cut = createMenuItem("Cut", KeyEvent.VK_U);
        JMenuItem Copy = createMenuItem("Copy", KeyEvent.VK_C);
        JMenuItem Paste = createMenuItem("Paste", KeyEvent.VK_P);
        JMenuItem Delete = createMenuItem("Delete", KeyEvent.VK_E);
        JMenuItem Selectall = createMenuItem("Select all", KeyEvent.VK_A);

        JMenu Zoom = new JMenu("Zoom");
        Zoom.setMnemonic(KeyEvent.VK_Z);

        JMenuItem in = createMenuItem("Zoom in", KeyEvent.VK_I);
        JMenuItem out = createMenuItem("Zoom out", KeyEvent.VK_O);
        JMenuItem restore = createMenuItem("Restore default zoom", KeyEvent.VK_R);

        Zoom.add(in);
        Zoom.add(out);
        Zoom.add(restore);

        // Add menu items to the "File" menu
        fileMenu.add(newtab);
        fileMenu.add(newwindow);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveas);
        fileMenu.add(saveall);
        fileMenu.addSeparator();
        fileMenu.add(pagesetup);
        fileMenu.add(print);
        fileMenu.addSeparator();
        fileMenu.add(closetab);
        fileMenu.add(closewindow);
        fileMenu.add(exitItem);

        editMenu.add(undo);
        editMenu.addSeparator();
        editMenu.add(Cut);
        editMenu.add(Copy);
        editMenu.add(Paste);
        editMenu.add(Delete);
        editMenu.addSeparator();
        editMenu.add(Selectall);

        viewMenu.add(Zoom);

        // Add the "File" menu to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(viewMenu);

        // Set the menu bar for the frame
        setJMenuBar(menuBar);

        // Create a text area with a scroll pane
        textArea = new JTextArea(); // Assign to the class member
        undoManager = new UndoManager(); // Initialize UndoManager
        Document doc = textArea.getDocument(); // Get the document associated with text area
        doc.addUndoableEditListener(new UndoableEditListener() { // Add undoable edit listener
            public void undoableEditHappened(javax.swing.event.UndoableEditEvent evt) {
                undoManager.addEdit(evt.getEdit());
            }
        });

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Set the size of the window
        setSize(500, 300);

        // Make the window visible
        setVisible(true);
    }

    // Create a menu item with the specified label, mnemonic, and action command
    private JMenuItem createMenuItem(String label, int mnemonic) {
        JMenuItem item = new JMenuItem(label);
        item.setMnemonic(mnemonic);
        item.addActionListener(this);
        return item;
    }

    // Action performed for menu items
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "Open":
                openFile();
                break;
            case "Save":
                saveFile();
                break;
            case "Save as":
                saveFileAs();
                break;
            case "Print":
                printFile();
                break;
            case "Exit":
                exitApplication();
                break;
            case "Undo":
                undo();
                break;
            case "Cut":
                textArea.cut();
                break;
            case "Copy":
                textArea.copy();
                break;
            case "Paste":
                textArea.paste();
                break;
            case "Delete":
                textArea.replaceSelection("");
                break;
            case "Select all":
                textArea.selectAll();
                break;
            case "Zoom in":
                zoomIn();
                break;
            case "Zoom out":
                zoomOut();
                break;
            case "Restore default zoom":
                restoreDefaultZoom();
                break;
        }
    }

    // Method to open a file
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
                textArea.setText(content.toString());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Method to save the content of the text area to a file
    private void saveFile() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                // Write the content of the text area to the file
                writer.write(textArea.getText());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Method to print the content of the text area
    private void printFile() {
        try {
            textArea.print();
        } catch (java.awt.print.PrinterException e) {
            JOptionPane.showMessageDialog(this, "Failed to print", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method to zoom in
    private void zoomIn() {
        Font currentFont = textArea.getFont();
        float newSize = currentFont.getSize() + 1;
        textArea.setFont(currentFont.deriveFont(newSize));
    }

    // Method to zoom out
    private void zoomOut() {
        Font currentFont = textArea.getFont();
        float newSize = currentFont.getSize() - 1;
        if (newSize > 0) {
            textArea.setFont(currentFont.deriveFont(newSize));
        }
    }

    // Method to restore default zoom
    private void restoreDefaultZoom() {
        textArea.setFont(UIManager.getFont("TextArea.font"));
    }

    // Method to undo the last edit
    private void undo() {
        if (undoManager != null && undoManager.canUndo()) {
            undoManager.undo();
        }
    }

    // Method to save the content of the text area to a specific file
    private void saveFileAs() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                // Write the content of the text area to the file
                writer.write(textArea.getText());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    // Method to exit the application
    private void exitApplication() {
        int option = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);
        if (option == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}

