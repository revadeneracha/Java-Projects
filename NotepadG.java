package ACTIVITY;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;

public class NotepadG extends JFrame {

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
        JMenuItem newtab = new JMenuItem("New tab");
        newtab.setIcon(getScaledIcon(""));
        newtab.setMnemonic(KeyEvent.VK_T);
        
        JMenuItem newwindow = new JMenuItem("New window");
        newwindow.setIcon(getScaledIcon(""));
        newwindow.setMnemonic(KeyEvent.VK_W);

        JMenuItem openItem = new JMenuItem("Open");
        openItem.setIcon(getScaledIcon(""));
        openItem.setMnemonic(KeyEvent.VK_O);

        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.setIcon(getScaledIcon(""));
        saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,ActionEvent.CTRL_MASK));
        
        JMenuItem saveas = new JMenuItem("Save as");
        saveas.setIcon(getScaledIcon(""));
        saveas.setMnemonic(KeyEvent.VK_A);
        

        JMenuItem saveall = new JMenuItem("Save all");
        saveall.setIcon(getScaledIcon(""));
        saveall.setMnemonic(KeyEvent.VK_L);
        

        JMenuItem pagesetup = new JMenuItem("Page setup");
        pagesetup.setIcon(getScaledIcon(""));
        pagesetup.setMnemonic(KeyEvent.VK_P);
        

        JMenuItem print = new JMenuItem("Print");
        print.setIcon(getScaledIcon(""));
        print.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P,ActionEvent.CTRL_MASK));
       

        JMenuItem closetab = new JMenuItem("Close tab");
        closetab.setIcon(getScaledIcon(""));
        closetab.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_T,ActionEvent.CTRL_MASK));

        JMenuItem closewindow = new JMenuItem("Close Window");
        closewindow.setIcon(getScaledIcon(""));
        closewindow.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W,ActionEvent.CTRL_MASK));


        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setIcon(getScaledIcon(""));
        exitItem.setMnemonic(KeyEvent.VK_X);

        // Add action listener to exit menu item
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        JMenuItem undo = new JMenuItem("Undo");
        undo.setIcon(getScaledIcon(""));
        undo.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_U,ActionEvent.CTRL_MASK));
        
        
        JMenuItem Cut = new JMenuItem("Cut");
        Cut.setIcon(getScaledIcon(""));
        Cut.setMnemonic(KeyEvent.VK_U);
        
        JMenuItem Copy = new JMenuItem("Copy");
        Copy.setIcon(getScaledIcon(""));
        Copy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,ActionEvent.CTRL_MASK));
        
        JMenuItem Paste = new JMenuItem("Paste");
        Paste.setIcon(getScaledIcon(""));
        Paste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V,ActionEvent.CTRL_MASK));
        
        JMenuItem Delete = new JMenuItem("Delete");
        Delete.setIcon(getScaledIcon(""));
        Delete.setMnemonic(KeyEvent.VK_E);
        
        JMenuItem Selectall = new JMenuItem("Select all");
        Selectall.setIcon(getScaledIcon(""));
        Selectall.setMnemonic(KeyEvent.VK_A);

        
        JMenu Zoom = new JMenu("Zoom");
        Zoom.setIcon(getScaledIcon(""));
        Zoom.setMnemonic(KeyEvent.VK_Z);

        
        JMenuItem in = new JMenuItem("Zoom in");
        in.setMnemonic(KeyEvent.VK_I);
        JMenuItem out = new JMenuItem("Zoom out");
        out.setMnemonic(KeyEvent.VK_O);
        JMenuItem restore = new JMenuItem("Restore default zoom");
        restore.setMnemonic(KeyEvent.VK_R);
        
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
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Add the scroll pane to the center of the layout
        add(scrollPane, BorderLayout.CENTER);

        // Set the size of the window
        setSize(500, 300);

        // Make the window visible
        setVisible(true);
    }

    // To make the icon to resize/crop it self
    private ImageIcon getScaledIcon(String path) {
        ImageIcon originalIcon = new ImageIcon(path);
        Image scaledImage = originalIcon.getImage().getScaledInstance(20, 20, Image.SCALE_DEFAULT);
        return new ImageIcon(scaledImage);
    }
}