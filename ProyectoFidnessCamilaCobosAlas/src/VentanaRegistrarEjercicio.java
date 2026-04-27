
import javax.swing.*;
import java.awt.*;

public class VentanaRegistrarEjercicio extends JFrame {
    private JTextField txtId;
    private JTextField txtNombre;
    private JComboBox<TipoEjercicio> cmbTipo;
    private JTextField txtMusculo;
    private JTextArea txtDescripcion;
    private JTextField txtExtra;

    public VentanaRegistrarEjercicio() {
        setTitle("Registrar ejercicio");
        setSize(420, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(6, 2, 10, 10));
        panelDatos.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panelDatos.add(new JLabel("ID:"));
        txtId = new JTextField();
        panelDatos.add(txtId);

        panelDatos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelDatos.add(txtNombre);

        panelDatos.add(new JLabel("Tipo:"));
        cmbTipo = new JComboBox<>(TipoEjercicio.values());
        panelDatos.add(cmbTipo);

        panelDatos.add(new JLabel("Músculo principal:"));
        txtMusculo = new JTextField();
        panelDatos.add(txtMusculo);

        panelDatos.add(new JLabel("Series o minutos:"));
        txtExtra = new JTextField();
        panelDatos.add(txtExtra);

        panelDatos.add(new JLabel("Cómo se ejecuta:"));
        txtDescripcion = new JTextArea(4, 20);
        panelDatos.add(new JScrollPane(txtDescripcion));

        add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCerrar = new JButton("Cerrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCerrar);

        add(panelBotones, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> guardarEjercicio());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void guardarEjercicio() {
        try {
            validarCampos();

            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            TipoEjercicio tipo = (TipoEjercicio) cmbTipo.getSelectedItem();
            String musculo = txtMusculo.getText().trim();
            String descripcion = txtDescripcion.getText().trim();
            int extra = Integer.parseInt(txtExtra.getText().trim());

            Ejercicio ejercicio;

            if (tipo == TipoEjercicio.CARDIO) {
                ejercicio = new EjercicioCardio(id, nombre, tipo, descripcion, musculo, extra);
            } else {
                ejercicio = new EjercicioFuerza(id, nombre, tipo, descripcion, musculo, extra);
            }

            GestorEjercicios.registrarEjercicio(ejercicio);
            JOptionPane.showMessageDialog(this, "Ejercicio guardado correctamente.");

            txtId.setText("");
            txtNombre.setText("");
            txtMusculo.setText("");
            txtDescripcion.setText("");
            txtExtra.setText("");

        } catch (CampoVacioException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID y series/minutos deben ser números.");
        }
    }

    private void validarCampos() throws CampoVacioException {
        if (txtId.getText().trim().isEmpty()
                || txtNombre.getText().trim().isEmpty()
                || txtMusculo.getText().trim().isEmpty()
                || txtDescripcion.getText().trim().isEmpty()
                || txtExtra.getText().trim().isEmpty()) {
            throw new CampoVacioException("Debe completar todos los campos.");
        }
    }
}