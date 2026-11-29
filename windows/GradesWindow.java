package windows;

import ui.components.*;
import ui.themes.BaseTheme;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradesWindow extends JFrame {
    private MyTable tabla;
    private MyTextField txtMateria;
    private MyTextField txtNota;
    private JLabel lblPromedio;

    public GradesWindow() {
        setTitle("Gestor de Notas");
        setSize(920, 640);
        setMinimumSize(new Dimension(520, 620));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        add(panelPrincipal);

        // Tabla en el centro
        tabla = new MyTable();
        JScrollPane scrollTabla = new JScrollPane(tabla);
        panelPrincipal.add(scrollTabla, BorderLayout.CENTER);

        // Panel inferior con campos y botones
        MyPanel panelInferior = new MyPanel();
        panelInferior.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        // Campos de texto
        txtMateria = new MyTextField(15);
        txtMateria.setToolTipText("Materia");
        txtMateria.setBorder(BorderFactory.createTitledBorder("Materia"));
        
        txtNota = new MyTextField(10);
        txtNota.setToolTipText("Nota");
        txtNota.setBorder(BorderFactory.createTitledBorder("Nota"));

        // Botones
        MyButton btnAgregar = new MyButton("Agregar");
        MyButton btnBorrar = new MyButton("Borrar");
        MyButton btnPromedio = new MyButton("Promedio");
        
        lblPromedio = new JLabel("Promedio: ---");
        lblPromedio.setFont(BaseTheme.FONT_BOLD);
        lblPromedio.setForeground(BaseTheme.TEXT_COLOR);

        // Agregar componentes al panel inferior
        panelInferior.add(txtMateria);
        panelInferior.add(txtNota);
        panelInferior.add(btnAgregar);
        panelInferior.add(btnBorrar);
        panelInferior.add(btnPromedio);
        panelInferior.add(lblPromedio);

        // Colocar panel abajo
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        // ================== TAREA 1: Acción Agregar ==================
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarNota();
            }
        });

        // ================== TAREA 2: Acción Borrar ==================
        btnBorrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                borrarNota();
            }
        });

        // ================== TAREA 3: Acción Promedio ==================
        btnPromedio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPromedio();
            }
        });

        setVisible(true);
    }

    // ============ Método para agregar nota ============
    private void agregarNota() {
        String materia = txtMateria.getText().trim();
        String textoNota = txtNota.getText().trim();

        // Validar que la materia no esté vacía
        if (materia.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "La materia no puede estar vacía", 
                "Error de validación", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validar que la nota sea un número
        int nota;
        try {
            nota = Integer.parseInt(textoNota);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "La nota debe ser un número entero", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validar rango de la nota
        if (nota < 0 || nota > 100) {
            JOptionPane.showMessageDialog(this, 
                "La nota debe estar entre 0 y 100", 
                "Error de validación", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Si todo está bien, agregar la fila
        tabla.addRow(materia, nota);
        
        // Limpiar campos
        txtMateria.setText("");
        txtNota.setText("");
        
        // Actualizar promedio automáticamente (puntos extra)
        actualizarPromedioAutomatico();
    }

    // ============ Método para borrar nota ============
    private void borrarNota() {
        boolean filaBorrada = tabla.removeSelectedRow();
        
        if (!filaBorrada) {
            JOptionPane.showMessageDialog(this, 
                "Seleccione una fila para borrar", 
                "Aviso", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            // Actualizar promedio automáticamente (puntos extra)
            actualizarPromedioAutomatico();
        }
    }

    // ============ Método para mostrar promedio ============
    private void mostrarPromedio() {
        double promedio = tabla.getAverage();
        
        if (promedio == -1.0) {
            JOptionPane.showMessageDialog(this, 
                "No hay notas para calcular el promedio", 
                "Promedio", 
                JOptionPane.INFORMATION_MESSAGE);
            lblPromedio.setText("Promedio: ---");
        } else {
            String promedioFormateado = String.format("%.2f", promedio);
            lblPromedio.setText("Promedio: " + promedioFormateado);
            JOptionPane.showMessageDialog(this, 
                "El promedio es: " + promedioFormateado, 
                "Promedio", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    // ============ Puntos extra: actualizar automáticamente ============
    private void actualizarPromedioAutomatico() {
        double promedio = tabla.getAverage();
        if (promedio == -1.0) {
            lblPromedio.setText("Promedio: ---");
        } else {
            lblPromedio.setText("Promedio: " + String.format("%.2f", promedio));
        }
    }
}