import java.awt.Color;

public class Function_Color {
    GUI gui; // panggil fungsi GUI

    public Function_Color(GUI gui) {
        this.gui = gui; // konstruktor gui
    }

    public void changeColor(String color) {
        switch (color) {
            case "White": 
                gui.window.getContentPane().setBackground(Color.white);
                gui.textArea.setBackground(Color.white); // set bg color
                gui.textArea.setForeground(Color.black); // set text color
                break;
            case "Black": 
                gui.window.getContentPane().setBackground(Color.black);
                gui.textArea.setBackground(Color.black);
                gui.textArea.setForeground(Color.white);
                break;
            case "Blue": 
                gui.window.getContentPane().setBackground(new Color(0,191,255));
                gui.textArea.setBackground(new Color(0,191,255)); // set bg color dengan RGB
                gui.textArea.setForeground(Color.white);
                break;
        }
    }
}
