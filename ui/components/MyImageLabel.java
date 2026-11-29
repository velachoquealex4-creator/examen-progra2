package ui.components;

import javax.swing.*;

public class MyImageLabel extends JLabel {
    public MyImageLabel() {
        super();
        setHorizontalAlignment(SwingConstants.CENTER);
    }

    public MyImageLabel(String rutaImagen) {
        this();
        try {
            setIcon(new ImageIcon(getClass().getResource(rutaImagen)));
        } catch (Exception e) {
            setText("Imagen no disponible");
        }
    }
}
