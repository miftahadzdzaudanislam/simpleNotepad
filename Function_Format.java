import java.awt.Font;

public class Function_Format {
    GUI gui; // panggil fungsi GUI
    Font arial, comicSansMS, timesNewRoman; // panggil font
    String selectedFont;

    public Function_Format(GUI gui) {
        this.gui = gui; // konstruktor gui
    }

    public void wordWrap() {
        // Cek apakah wrap nyala
        if (gui.wordWrapOn == false) {
            gui.wordWrapOn = true;
            gui.textArea.setLineWrap(true); // set wrap
            gui.textArea.setWrapStyleWord(true); // set wrap diantara kata 
            gui.iwrap.setText("Word Wrap: On"); // set teks menu jadi on
        } else if (gui.wordWrapOn == true) {
            gui.wordWrapOn = false;
            gui.textArea.setLineWrap(false); // set wrap
            gui.textArea.setWrapStyleWord(false); // set wrap diantara kata 
            gui.iwrap.setText("Word Wrap: Off"); // set teks menu jadi off
        }
    }

    public void createFont(int fontSize) {
        arial = new Font("Arial", Font.PLAIN, fontSize); // inisiasi font Arial dengan fonsize
        comicSansMS = new Font("Comic Sans MS", Font.PLAIN, fontSize); // inisiasi font CSMS dengan fonsize
        timesNewRoman = new Font("Times New Roman", Font.PLAIN, fontSize); // inisiasi font TNR dengan fonsize

        setFont(selectedFont);
    }

    public void setFont(String font) {
        selectedFont = font; // ambil selected font

        // font yang didapatkan
        switch (selectedFont) {
            case "Arial": gui.textArea.setFont(arial); break;
            case "Comic Sans MS": gui.textArea.setFont(comicSansMS); break;
            case "Times New Roman": gui.textArea.setFont(timesNewRoman); break;
        }
    }
}
