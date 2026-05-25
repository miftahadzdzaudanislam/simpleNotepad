import java.awt.event.*;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.event.UndoableEditEvent;
import javax.swing.event.UndoableEditListener;
import javax.swing.undo.UndoManager;

public class GUI implements ActionListener {
    JFrame window; // membuat kotak frame

    // TEXT AREA
    JTextArea textArea; // membuat teks area
    JScrollPane scrollPane; // membuat scroll panel
    boolean wordWrapOn = false; // membuat word wrap

    // TOP MENU BAR
    JMenuBar menuBar; // membuat menu bar
    JMenu menuFile, menuEdit, menuFormat, menuColor; // membuat menu
    // FILE MENU
    JMenuItem iNew, iOpen, iSave, iSaveAs, iExit; // membuat menu item
    // EDIT MENU
    JMenuItem iUndo, iRedo;
    // FORMAT MENU
    JMenuItem iwrap, iFontArial, iFontCSMS, iFontTNR, iFontSize8, iFontSize12, iFontSize16, iFontSize20, iFontSize24, iFontSize28;
    JMenu menuFont, menuFontSize;
    // COLOR MENU
    JMenuItem iColor1, iColor2, iColor3;

    Function_File file = new Function_File(this); // inisiasi fungsi file
    Function_Format format = new Function_Format(this); // inisiasi fungsi format
    Function_Color color = new Function_Color(this); // inisiasi fungsi color
    Function_Edit edit = new Function_Edit(this); // inisiasi fungsi edit

    KeyHandler kHandler = new KeyHandler(this); // inisiasi fungsi keyhandler

    UndoManager um = new UndoManager(); // inisiasi undo manager

    public static void main(String[] args) {
        new GUI();
    }

    public GUI() {
        createWindow(); // panggil frame window
        createTextArea(); // panggil teks area
        createMenuBar(); // panggil menu bar
        createFileMenu(); // panggil file menu
        createEditMenu(); // penggul edit menu
        createFormatMenu(); // panggil format menu
        createColorMenu(); // panggil color menu
        
        format.selectedFont = "Arial"; // default font
        format.createFont(16); // default font size
        format.wordWrap();

        color.changeColor("White"); // default color

        window.setVisible(true); // visibel frame
    }

    public void createWindow() {
        window = new JFrame("Simple NotePad"); // inisiasi dan nama aplikasi
        window.setSize(800, 600); // ukuran frame
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // set tombol close
        window.setLocationRelativeTo(null); // jendela ditengah
        window.setResizable(false); // tombol maximum
    }

    public void createTextArea() {
        textArea = new JTextArea(); // inisiasi teks area

        // Menambah fungsi key listener pada teks area
        textArea.addKeyListener(kHandler);

        // Format untuk menambah fungsi undo & redo ke teks area
        textArea.getDocument().addUndoableEditListener(
            new UndoableEditListener() {
                public void undoableEditHappened(UndoableEditEvent e) {
                    um.addEdit(e.getEdit());
                }
            }
        );

        scrollPane = new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED); // inisiasi scroll saat ada teksarea dan visibel nya
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        window.add(scrollPane); // menambah scroll panel
    }

    public void createMenuBar() {
        menuBar = new JMenuBar(); // inisiasi menu bar
        window.setJMenuBar(menuBar); // set menu bar ke frame

        menuFile = new JMenu("File"); // inisiasi menu File
        menuBar.add(menuFile); // menambah menu File

        menuEdit = new JMenu("Edit"); // inisiasi menu Edit
        menuBar.add(menuEdit); // menambah menu Edit

        menuFormat = new JMenu("Format"); // inisiasi menu Format
        menuBar.add(menuFormat); // menambah menu Format

        menuColor = new JMenu("Color"); // inisiasi menu Color
        menuBar.add(menuColor); // menambah menu Color
    }

    public void createFileMenu() {
        iNew = new JMenuItem("New"); // inisiasi menu item New
        iNew.addActionListener(this); // implemet action listener ke GUI
        iNew.setActionCommand("New"); // set action command
        menuFile.add(iNew); // menambah menu file New

        iOpen = new JMenuItem("Open"); // inisiasi menu item Open
        iOpen.addActionListener(this);
        iOpen.setActionCommand("Open");
        menuFile.add(iOpen); // menambah menu file Open

        iSave = new JMenuItem("Save"); // inisiasi menu item Save
        iSave.addActionListener(this);
        iSave.setActionCommand("Save");
        menuFile.add(iSave); // menambah menu file Save

        iSaveAs = new JMenuItem("SaveAs"); // inisiasi menu item SaveAs
        iSaveAs.addActionListener(this);
        iSaveAs.setActionCommand("SaveAs");
        menuFile.add(iSaveAs); // menambah menu file SaveAs

        iExit = new JMenuItem("Exit"); // inisiasi menu item Exit
        iExit.addActionListener(this);
        iExit.setActionCommand("Exit");
        menuFile.add(iExit); // menambah menu file Exit
    }

    public void createEditMenu() {
        iUndo = new JMenuItem("Undo"); // inisiasi menu item Undo
        iUndo.addActionListener(this);
        iUndo.setActionCommand("Undo");
        menuEdit.add(iUndo); // menambah menu file Undo

        iRedo = new JMenuItem("Redo"); // inisiasi menu item Redo
        iRedo.addActionListener(this);
        iRedo.setActionCommand("Redo");
        menuEdit.add(iRedo); // menambah menu file Redo
    }

    public void createFormatMenu() {
        iwrap = new JMenuItem("Word Wrap: Off"); // inisiasi menu item Word wrap
        iwrap.addActionListener(this);
        iwrap.setActionCommand("Word Wrap");
        menuFormat.add(iwrap); // menambah menu format Word Wrap

        menuFont = new JMenu("Font"); // inisiasi menu Font
        menuFormat.add(menuFont); // menambah menu format Font

        iFontArial = new JMenuItem("Arial"); // inisiasi submenu font Arial
        iFontArial.addActionListener(this);
        iFontArial.setActionCommand("Arial");
        menuFont.add(iFontArial); // menambah submenu font Arial

        iFontCSMS = new JMenuItem("Comic Sans MS"); // inisiasi submenu font CSMS
        iFontCSMS.addActionListener(this);
        iFontCSMS.setActionCommand("Comic Sans MS");
        menuFont.add(iFontCSMS); // menambah submenu font CSMS

        iFontTNR = new JMenuItem("Times New Roman"); // inisiasi submenu font TNR
        iFontTNR.addActionListener(this);
        iFontTNR.setActionCommand("Times New Roman");
        menuFont.add(iFontTNR); // menambah submenu font TNR

        menuFontSize = new JMenu("Font Size"); // inisiasi menu Font Size
        menuFormat.add(menuFontSize); // menambah menu format Font Size

        iFontSize8 = new JMenuItem("8"); // inisiasi submenu font size 8
        iFontSize8.addActionListener(this);
        iFontSize8.setActionCommand("size8");
        menuFontSize.add(iFontSize8); // menambah submenu font size 8

        iFontSize12 = new JMenuItem("12"); // inisiasi submenu font size 12
        iFontSize12.addActionListener(this);
        iFontSize12.setActionCommand("size12");
        menuFontSize.add(iFontSize12); // menambah submenu font size 12

        iFontSize16 = new JMenuItem("16"); // inisiasi submenu font size 16
        iFontSize16.addActionListener(this);
        iFontSize16.setActionCommand("size16");
        menuFontSize.add(iFontSize16); // menambah submenu font size 16

        iFontSize20 = new JMenuItem("20"); // inisiasi submenu font size 20
        iFontSize20.addActionListener(this);
        iFontSize20.setActionCommand("size20");
        menuFontSize.add(iFontSize20); // menambah submenu font size 20

        iFontSize24 = new JMenuItem("24"); // inisiasi submenu font size 24
        iFontSize24.addActionListener(this);
        iFontSize24.setActionCommand("size24");
        menuFontSize.add(iFontSize24); // menambah submenu font size 24

        iFontSize28 = new JMenuItem("28"); // inisiasi submenu font size 28
        iFontSize28.addActionListener(this);
        iFontSize28.setActionCommand("size28");
        menuFontSize.add(iFontSize28); // menambah submenu font size 28
    }

    public void createColorMenu() {
        iColor1 = new JMenuItem("White"); // inisiasi menu item Color White
        iColor1.addActionListener(this);
        iColor1.setActionCommand("White");
        menuColor.add(iColor1); // menambah menu format Color White

        iColor2 = new JMenuItem("Black"); // inisiasi menu item Color Black
        iColor2.addActionListener(this);
        iColor2.setActionCommand("Black");
        menuColor.add(iColor2); // menambah menu format Color Black

        iColor3 = new JMenuItem("Blue"); // inisiasi menu item Color Blue
        iColor3.addActionListener(this);
        iColor3.setActionCommand("Blue");
        menuColor.add(iColor3); // menambah menu format Color Blue
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand(); // get action listener

        // command yang didapatkan dari action listener
        switch (command) {
            case "New": file.newFile(); break;
            case "Open": file.open(); break;
            case "Save": file.save(); break;
            case "SaveAs": file.saveAs(); break;
            case "Exit": file.exit(); break;

            case "Undo": edit.undo(); break;
            case "Redo": edit.redo(); break;

            case "Word Wrap": format.wordWrap(); break;
            case "Arial": format.setFont(command); break;
            case "Comic Sans MS": format.setFont(command); break;
            case "Times New Roman": format.setFont(command); break;
            case "size8": format.createFont(8); break;
            case "size12": format.createFont(12); break;
            case "size16": format.createFont(16); break;
            case "size20": format.createFont(20); break;
            case "size24": format.createFont(24); break;
            case "size28": format.createFont(28); break;

            case "White": color.changeColor(command);; break;
            case "Black": color.changeColor(command);; break;
            case "Blue": color.changeColor(command);; break;
        }
    }
}