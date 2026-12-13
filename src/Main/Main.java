package Main;

import UI.GameGUI;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                GameGUI::new
        );
    }
}
