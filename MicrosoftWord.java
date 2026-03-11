package GUI_BASICS;

import javax.swing.*;
import java.awt.*;

public class MicrosoftWord extends JFrame {

    public MicrosoftWord() {
        setTitle("Microsoft Word 2000");
        setIconImage(new ImageIcon("C:\\Users\\USER\\Downloads\\th (6).jpg").getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------------- MENU BAR ----------------
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        fileMenu.add(new JMenuItem("New"));
        fileMenu.add(new JMenuItem("Open"));
        fileMenu.add(new JMenuItem("Close"));
        fileMenu.addSeparator();
        fileMenu.add(new JMenuItem("Save"));
        fileMenu.add(new JMenuItem("Save As"));
        fileMenu.addSeparator();
        fileMenu.add(new JMenuItem("Page Setup"));
        fileMenu.add(new JMenuItem("Print Preview"));
        fileMenu.add(new JMenuItem("Print"));
        fileMenu.addSeparator();
        fileMenu.add(new JMenuItem("Exit"));

        JMenu editMenu = new JMenu("Edit");
        editMenu.add(new JMenuItem("Undo"));
        editMenu.add(new JMenuItem("Redo"));
        editMenu.addSeparator();
        editMenu.add(new JMenuItem("Cut"));
        editMenu.add(new JMenuItem("Copy"));
        editMenu.add(new JMenuItem("Paste"));
        editMenu.addSeparator();
        editMenu.add(new JMenuItem("Find"));
        editMenu.add(new JMenuItem("Replace"));
        editMenu.add(new JMenuItem("Go To"));

        JMenu viewMenu = new JMenu("View");
        viewMenu.add(new JMenuItem("Normal"));
        viewMenu.add(new JMenuItem("Web Layout"));
        viewMenu.add(new JMenuItem("Print Layout"));
        viewMenu.addSeparator();
        viewMenu.add(new JMenuItem("Toolbars"));
        viewMenu.add(new JMenuItem("Ruler"));
        viewMenu.add(new JMenuItem("Header and Footer"));
        viewMenu.addSeparator();
        viewMenu.add(new JMenuItem("Zoom"));

        JMenu insertMenu = new JMenu("Insert");
        insertMenu.add(new JMenuItem("Break"));
        insertMenu.add(new JMenuItem("Page Numbers"));
        insertMenu.add(new JMenuItem("Date and Time"));
        insertMenu.add(new JMenuItem("AutoText"));
        insertMenu.add(new JMenuItem("Field"));
        insertMenu.add(new JMenuItem("Symbol"));
        insertMenu.add(new JMenuItem("Comment"));

        // Submenu: Insert → Picture
        JMenu pictureMenu = new JMenu("Picture");
        pictureMenu.add(new JMenuItem("From File"));
        pictureMenu.add(new JMenuItem("Clip Art"));
        pictureMenu.add(new JMenuItem("AutoShapes"));
        pictureMenu.add(new JMenuItem("WordArt"));
        pictureMenu.add(new JMenuItem("Chart"));
        insertMenu.add(pictureMenu);

        insertMenu.add(new JMenuItem("Text Box"));
        insertMenu.add(new JMenuItem("File"));

        JMenu formatMenu = new JMenu("Format");
        formatMenu.add(new JMenuItem("Font"));
        formatMenu.add(new JMenuItem("Paragraph"));
        formatMenu.add(new JMenuItem("Bullets and Numbering"));
        formatMenu.add(new JMenuItem("Borders and Shading"));
        formatMenu.add(new JMenuItem("Columns"));
        formatMenu.add(new JMenuItem("Tabs"));

        // Submenu: Format → AutoFormat
        JMenu autoFormatMenu = new JMenu("AutoFormat");
        autoFormatMenu.add(new JMenuItem("Styles"));
        autoFormatMenu.add(new JMenuItem("Templates"));
        formatMenu.add(autoFormatMenu);

        JMenu toolsMenu = new JMenu("Tools");
        toolsMenu.add(new JMenuItem("Spelling and Grammar"));
        toolsMenu.add(new JMenuItem("Language"));
        toolsMenu.add(new JMenuItem("Word Count"));
        toolsMenu.addSeparator();
        toolsMenu.add(new JMenuItem("Track Changes"));
        toolsMenu.add(new JMenuItem("AutoCorrect Options"));
        toolsMenu.add(new JMenuItem("Options"));

        // Submenu: Tools → Macro
        JMenu macroMenu = new JMenu("Macro");
        macroMenu.add(new JMenuItem("Record New Macro"));
        macroMenu.add(new JMenuItem("Stop Recording"));
        macroMenu.add(new JMenuItem("Macros"));
        toolsMenu.addSeparator();
        toolsMenu.add(macroMenu);

        JMenu tableMenu = new JMenu("Table");
        tableMenu.add(new JMenuItem("Insert Table"));

        // Submenu: Table → Delete
        JMenu deleteMenu = new JMenu("Delete");
        deleteMenu.add(new JMenuItem("Cells"));
        deleteMenu.add(new JMenuItem("Rows"));
        deleteMenu.add(new JMenuItem("Columns"));
        deleteMenu.add(new JMenuItem("Table"));
        tableMenu.add(deleteMenu);

        // Submenu: Table → Select
        JMenu selectMenu = new JMenu("Select");
        selectMenu.add(new JMenuItem("Cell"));
        selectMenu.add(new JMenuItem("Row"));
        selectMenu.add(new JMenuItem("Column"));
        selectMenu.add(new JMenuItem("Table"));
        tableMenu.add(selectMenu);

        tableMenu.add(new JMenuItem("Merge Cells"));
        tableMenu.add(new JMenuItem("Split Cells"));
        tableMenu.add(new JMenuItem("Table AutoFormat"));

        JMenu windowMenu = new JMenu("Window");
        windowMenu.add(new JMenuItem("New Window"));
        windowMenu.add(new JMenuItem("Arrange All"));
        windowMenu.add(new JMenuItem("Split"));

        // Submenu: Window → Switch Windows
        JMenu switchMenu = new JMenu("Switch Windows");
        switchMenu.add(new JMenuItem("Document1"));
        switchMenu.add(new JMenuItem("Document2"));
        windowMenu.add(switchMenu);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.add(new JMenuItem("Microsoft Word Help"));
        helpMenu.add(new JMenuItem("What's This?"));
        helpMenu.addSeparator();
        helpMenu.add(new JMenuItem("About Microsoft Word"));

        // Add menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(viewMenu);
        menuBar.add(insertMenu);
        menuBar.add(formatMenu);
        menuBar.add(toolsMenu);
        menuBar.add(tableMenu);
        menuBar.add(windowMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        // ---------------- TOOLBAR ----------------
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 2));
        toolPanel.setBackground(new Color(224, 224, 224));

        toolPanel.add(createIconButton("New File", "C:\\Users\\USER\\Downloads\\file-new-icon-230x256-0ttewb1e.png"));
        toolPanel.add(createIconButton("Open File", "C:\\Users\\USER\\Downloads\\image_processing20210620-7559-6c0cwz.png"));
        toolPanel.add(createIconButton("Save File", "C:\\Users\\USER\\Downloads\\save-icon-1024x1024-zs1svl4r.png"));

        toolPanel.add(createIconButton("Print", "C:\\Users\\USER\\Downloads\\google-print-icon-29.jpg"));
        toolPanel.add(createIconButton("Print Preview", "C:\\Users\\USER\\Downloads\\document-print-preview-symbolic-icon-256x256-vjjpriwv.png"));
        toolPanel.add(createIconButton("Cut", "C:\\Users\\USER\\Downloads\\th (5).jpg"));
        toolPanel.add(createIconButton("Copy", "C:\\Users\\USER\\Downloads\\copy-icon-vector-26.jpg"));
        toolPanel.add(createIconButton("Paste", "C:\\Users\\USER\\Downloads\\paste-icon-25.jpg"));
        toolPanel.add(createIconButton("Undo", "C:\\Users\\USER\\Downloads\\102558.png"));
        toolPanel.add(createIconButton("Redo", "C:\\Users\\USER\\Downloads\\880996.png"));
        toolPanel.add(createIconButton("Insert Table", "C:\\Users\\USER\\Downloads\\insert-table-icon-256x256-yrsqzu9h.png"));

        toolPanel.add(Box.createHorizontalStrut(10));

        JComboBox<String> zoomBox = new JComboBox<>(new String[]{"100%", "75%", "50%"});
        zoomBox.setPreferredSize(new Dimension(60, 24));
        toolPanel.add(zoomBox);

        toolPanel.add(createIconButton("Help", "C:\\Users\\USER\\Downloads\\free-help-icon-1.jpg"));

        JComboBox<String> styleBox = new JComboBox<>(new String[]{"Normal", "Heading 1", "Heading 2"});
        styleBox.setPreferredSize(new Dimension(100, 24));
        toolPanel.add(styleBox);

        JComboBox<String> fontBox = new JComboBox<>(new String[]{"Times New Roman", "Arial", "Calibri"});
        fontBox.setPreferredSize(new Dimension(150, 24));
        toolPanel.add(fontBox);

        JComboBox<String> sizeBox = new JComboBox<>(new String[]{"10", "11", "12", "14", "16"});
        sizeBox.setPreferredSize(new Dimension(60, 24));
        toolPanel.add(sizeBox);

        toolPanel.add(createIconButton("Bold", "C:\\Users\\USER\\Downloads\\letter-b-icon-png-23.png"));
        toolPanel.add(createIconButton("Italic", "C:\\Users\\USER\\Downloads\\italic-icon-8.jpg"));
        toolPanel.add(createIconButton("Underline", "C:\\Users\\USER\\Downloads\\image_processing20210620-27954-1sl5htu.png"));
        toolPanel.add(createIconButton("Align Left", "C:\\Users\\USER\\Downloads\\align-left-icon-0.jpg"));
        toolPanel.add(createIconButton("Center", "C:\\Users\\USER\\Downloads\\154590.png"));
        toolPanel.add(createIconButton("Align Right", "C:\\Users\\USER\\Downloads\\154819.png"));
        toolPanel.add(createIconButton("Justify", "C:\\Users\\USER\\Downloads\\10140090.png"));
        toolPanel.add(createIconButton("Bullets", "C:\\Users\\USER\\Downloads\\image_processing20210627-9645-1vp9jg4.png"));
        toolPanel.add(createIconButton("Numbering", "C:\\Users\\USER\\Downloads\\numbering-icon-23.jpg"));
        toolPanel.add(createIconButton("Decrease Indent", "C:\\Users\\USER\\Downloads\\indent-decrease_2.png"));
        toolPanel.add(createIconButton("Increase Indent", "C:\\Users\\USER\\Downloads\\image_processing20210621-18852-1sfpwez.png"));
        toolPanel.add(createIconButton("Borders", "C:\\Users\\USER\\Downloads\\border_none_sign_template_flat_symmetrical_squares_shape_layout_6921423.jpg"));
        toolPanel.add(createIconButton("Text Color", "C:\\Users\\USER\\Downloads\\text-color-icon-2.jpg"));

        add(toolPanel, BorderLayout.NORTH);

        // ---------------- CENTER PANEL WITH RULERS & SLIDER ----------------
        JPanel centerPanel = new JPanel(new BorderLayout());

        // Create slider
        JSlider zoomSlider = new JSlider(10, 200, 100);
        zoomSlider.setMajorTickSpacing(50);
        zoomSlider.setMinorTickSpacing(10);
        zoomSlider.setPaintTicks(true);
        zoomSlider.setPaintLabels(true);

        // Horizontal and vertical rulers
        JPanel horizontalRuler = createRuler(true);
        JPanel verticalRuler = createRuler(false);

        JTextPane pageArea = new JTextPane();
        pageArea.setBackground(Color.WHITE);
        pageArea.setPreferredSize(new Dimension(800, 1000));
        pageArea.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        pageArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(pageArea,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        scrollPane.setColumnHeaderView(horizontalRuler);
        scrollPane.setRowHeaderView(verticalRuler);

        // Panel for slider and scroll pane
        JPanel scrollWithSlider = new JPanel(new BorderLayout());
        scrollWithSlider.add(zoomSlider, BorderLayout.NORTH);
        scrollWithSlider.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(scrollWithSlider, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        // ---------------- STATUS BAR ----------------
        JLabel statusBar = new JLabel("Page: 1 of 1");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        add(statusBar, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Creates a ruler for horizontal or vertical alignment
    private JPanel createRuler(boolean horizontal) {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.GRAY);
                int interval = 10;
                int max = horizontal ? getWidth() : getHeight();
                for (int i = 0; i < max; i += interval) {
                    if (horizontal) {
                        g.drawLine(i, 0, i, i % 50 == 0 ? 15 : 7);
                        if (i % 50 == 0) g.drawString(String.valueOf(i), i + 2, 20);
                    } else {
                        g.drawLine(0, i, i % 50 == 0 ? 15 : 7, i);
                        if (i % 50 == 0) g.drawString(String.valueOf(i), 2, i + 10);
                    }
                }
            }

            public Dimension getPreferredSize() {
                return horizontal ? new Dimension(0, 25) : new Dimension(25, 0);
            }
        };
    }

    // Utility to create buttons with icons and tooltips
    private JButton createIconButton(String tooltip, String iconPath) {
        JButton button = new JButton();
        try {
            ImageIcon icon = new ImageIcon(iconPath);
            Image scaled = icon.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            button.setText(tooltip);
        }
        button.setToolTipText(tooltip);
        button.setPreferredSize(new Dimension(24, 24));
        return button;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MicrosoftWord::new);
    }
}
