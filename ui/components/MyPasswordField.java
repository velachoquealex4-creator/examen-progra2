package ui.components;

import ui.themes.BaseTheme;
import javax.swing.*;
import java.awt.*;

public class MyPasswordField extends JPasswordField {
    public MyPasswordField(int columnas) {
        super(columnas);
        setFont(BaseTheme.FONT_NORMAL);
        setBackground(BaseTheme.INPUT_BACKGROUND);
        setForeground(BaseTheme.TEXT_COLOR);
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        setPreferredSize(new Dimension(200, 30));
    }
}
