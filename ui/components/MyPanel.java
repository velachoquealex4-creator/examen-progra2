package ui.components;

import ui.themes.BaseTheme;
import javax.swing.*;

public class MyPanel extends JPanel {
    public MyPanel() {
        super();
        setBackground(BaseTheme.PANEL_COLOR);
        setLayout(null);
    }

    public MyPanel(boolean doubleBuffering) {
        super(doubleBuffering);
        setBackground(BaseTheme.PANEL_COLOR);
    }
}
