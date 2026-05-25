import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    GUI gui; // panggil fungsi GUI

    public KeyHandler(GUI gui) {
        this.gui = gui; // konstruktor gui
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode(); // ambil tombol
        boolean ctrl = e.isControlDown(); // ambil tombol ctrl
        boolean shift = e.isShiftDown(); // ambil tombol shift
        boolean alt = e.isAltDown(); // ambil tombol alt

        if (shift && ctrl && code == KeyEvent.VK_S) {
            gui.file.saveAs();
        } else if (ctrl && code == KeyEvent.VK_S) {
            gui.file.save();
        }
        if (alt && code == KeyEvent.VK_F) {
            gui.menuFile.doClick();
        }
        if (ctrl && code == KeyEvent.VK_Z) {
            gui.edit.undo();
        }
        if (ctrl && code == KeyEvent.VK_Y) {
            gui.edit.redo();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        
    }
}