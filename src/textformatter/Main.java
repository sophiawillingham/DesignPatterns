package textformatter;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {

        // launch text formatter interface
        SwingUtilities.invokeLater(() -> {
            TextFormatterGUI gui = new TextFormatterGUI();
            gui.setVisible(true);
        });
    }
}