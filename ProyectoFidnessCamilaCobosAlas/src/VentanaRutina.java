
import javax.swing.*;
import java.awt.*;

public class VentanaRutina extends JFrame {
    private JTextField txtId;
    private JTextArea areaRutina;

    public VentanaRutina() {
        setTitle("Crear / Editar rutina");
        setSize(450, 360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();
        panelSuperior.add(new JLabel("ID del ejercicio:"));

        txtId = new JTextField(10);
        panelSuperior.add(txtId);

        JButton btnAgregar = new JButton("Agregar");
        JButton btnQuitar = new JButton("Quitar");

        panelSuperior.add(btnAgregar);
        panelSuperior.add(btnQuitar);

        add(panelSuperior, BorderLayout.NORTH);

        areaRutina = new JTextArea();
        areaRutina.setEditable(false);
        add(new JScrollPane(areaRutina), BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> agregarEjercicio());
        btnQuitar.addActionListener(e -> quitarEjercicio());

        actualizarArea();
    }

    private void agregarEjercicio() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Ejercicio e = GestorEjercicios.obtenerPorId(id);
            GestorRutina.getRutinaActual().agregarEjercicio(e);
            actualizarArea();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Debe escribir un ID válido.");
        } catch (EjercicioNoEncontradoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void quitarEjercicio() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            boolean eliminado = GestorRutina.getRutinaActual().quitarEjercicio(id);

            if (!eliminado) {
                JOptionPane.showMessageDialog(this, "Ese ejercicio no está en la rutina.");
            }

            actualizarArea();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Debe escribir un ID válido.");
        }
    }

    private void actualizarArea() {
        areaRutina.setText(GestorRutina.getRutinaActual().listarRutina());
    }
}