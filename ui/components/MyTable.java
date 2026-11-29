package ui.components;

import ui.themes.BaseTheme;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class MyTable extends JTable {
    private DefaultTableModel modelo;

    public MyTable(TableModel modelo) {
        super(modelo);
        this.modelo = (DefaultTableModel) modelo;
        configurarEstilo();
    }

    public MyTable() {
        super();
        modelo = new DefaultTableModel(new Object[]{"Materia", "Nota"}, 0);
        setModel(modelo);
        configurarEstilo();
        // Datos de prueba
        addRow("Matemáticas", 85);
        addRow("Ciencias", 72);
    }

    private void configurarEstilo() {
        setFont(BaseTheme.FONT_NORMAL);
        setRowHeight(25);
        setBackground(Color.WHITE);
        setForeground(BaseTheme.TEXT_COLOR);
        setGridColor(Color.LIGHT_GRAY);
        getTableHeader().setFont(BaseTheme.FONT_BOLD);
        getTableHeader().setBackground(BaseTheme.BUTTON_COLOR);
        getTableHeader().setForeground(Color.WHITE);
        setSelectionBackground(BaseTheme.BUTTON_COLOR.brighter());
        setSelectionForeground(Color.WHITE);
    }

    // ✅ Método para agregar fila
    public void addRow(String materia, int nota) {
        modelo.addRow(new Object[]{materia, nota});
    }

    // ✅ Método para borrar fila seleccionada
    public boolean removeSelectedRow() {
        int filaSeleccionada = getSelectedRow();
        if (filaSeleccionada == -1) {
            return false;
        }
        modelo.removeRow(filaSeleccionada);
        return true;
    }

    // ✅ Método para calcular promedio ← AQUÍ ESTÁ EL QUE FALTABA
    public double getAverage() {
        int totalFilas = modelo.getRowCount();
        if (totalFilas == 0) {
            return -1.0;
        }
        
        double suma = 0.0;
        for (int i = 0; i < totalFilas; i++) {
            Object valor = modelo.getValueAt(i, 1);
            if (valor instanceof Number) {
                suma += ((Number) valor).doubleValue();
            }
        }
        return suma / totalFilas;
    }
}
