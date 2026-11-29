package ui.components;

import ui.themes.BaseTheme;
import javax.swing.*;
import java.awt.*;

public class MyButton extends JButton {
    public MyButton(String texto) {
        super(texto);
        setFont(BaseTheme.FONT_NORMAL);
        setBackground(BaseTheme.BUTTON_COLOR);
        setForeground(BaseTheme.BUTTON_TEXT);
        setFocusPainted(false);
        setBorderPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(120, 35));
    }
}
