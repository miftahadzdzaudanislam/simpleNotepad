import java.awt.FileDialog;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

public class Function_File {
    GUI gui; // panggil fungsi GUI
    String fileName;
    String fileAddress;

    public Function_File(GUI gui) {
        this.gui = gui; // konstruktor gui
    }

    public void newFile() {
        gui.textArea.setText(""); // set text area kosong
        gui.window.setTitle("New"); // membuat nama file menjadi new

        fileName = null;
        fileAddress = null;
    }

    public void open() {
        FileDialog fd = new FileDialog(gui.window, "Open", FileDialog.LOAD); // inisiasi file dialog
        fd.setVisible(true); // visibel file dialog

        if (fd.getFile() != null) {
            fileName = fd.getFile(); // ambil nama file
            fileAddress = fd.getDirectory(); // ambil path file
            gui.window.setTitle(fileName); // set nama file
        }
        // System.out.println("File Address and file name " + fileAddress + fileName); // debugging alamat file

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileAddress + fileName)); // baca isi file dengan fileAddress
            gui.textArea.setText("");
            String line = null;
            
            // baca isi file berdasarkan baris
            while ((line = br.readLine()) != null) {
                gui.textArea.append(line + "\n");
            }
            br.close();
            gui.um.discardAllEdits();
        } catch (Exception e) {
            System.out.println("FILE NOT OPENED!");
        }
    }

    public void save() {
        // Cek apakah sudah ada nama file
        if (fileName == null) {
            saveAs(); // lakukan save as / buat file baru
        } else {
            try {
                FileWriter fw = new FileWriter(fileAddress + fileName); // inisiasi file writer untuk buat file
                fw.write(gui.textArea.getText()); // buat file sesuai isi
                gui.window.setTitle(fileName); // set nama file
                fw.close();
            } catch (Exception e) {
                System.out.println("SOMETHING WRONG!");
            }
        }
    }

    public void saveAs() {
        FileDialog fd = new FileDialog(gui.window, "Save", FileDialog.SAVE); // inisiasi file dialog
        fd.setVisible(true); // visibel file dialog

        if (fd.getFile() != null) {
            fileName = fd.getFile(); // ambil nama file
            fileAddress = fd.getDirectory(); // ambil path file
            gui.window.setTitle(fileName); // set nama file
            
            try {
                FileWriter fw = new FileWriter(fileAddress + fileName); // inisiasi file writer untuk buat file
                fw.write(gui.textArea.getText()); // buat file sesuai isi
                fw.close();
            } catch (Exception e) {
                System.out.println("SOMETHING WRONG!");
            }
        }
    }

    public void exit() {
        System.exit(0); // matikan aplikasi
    }
}
