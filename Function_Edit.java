public class Function_Edit {
    GUI gui; // panggil fungsi GUI

    public Function_Edit(GUI gui) {
        this.gui = gui; // konstruktor gui
    }

    public void undo() {
        if (gui.um.canUndo()) {
            gui.um.undo();
        }
    }

    public void redo() {
        if (gui.um.canRedo()) {
            gui.um.redo();
        }
    }
}
