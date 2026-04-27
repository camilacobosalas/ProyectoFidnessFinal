
import javax.swing.*;
import java.awt.*;

public class VentanaMenu extends JFrame {

    public VentanaMenu(Usuario usuario) {
        setTitle("Menú principal");
        setSize(420, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        JLabel lblBienvenida = new JLabel("Bienvenida, " + usuario.getNombreUsuario(), SwingConstants.CENTER);

        JButton btnRegistrar = new JButton("1. Registrar ejercicio");
        JButton btnConsultar = new JButton("2. Consultar ejercicios");
        JButton btnRutina = new JButton("3. Crear / Editar rutina");
        JButton btnExportar = new JButton("4. Exportar rutina");
        JButton btnCerrarSesion = new JButton("5. Cerrar sesión");

        add(lblBienvenida);
        add(btnRegistrar);
        add(btnConsultar);
        add(btnRutina);
        add(btnExportar);
        add(btnCerrarSesion);

        btnRegistrar.addActionListener(e -> new VentanaRegistrarEjercicio().setVisible(true));
        btnConsultar.addActionListener(e -> new VentanaConsultarEjercicios().setVisible(true));
        btnRutina.addActionListener(e -> new VentanaRutina().setVisible(true));
        btnExportar.addActionListener(e -> exportarRutina());
        btnCerrarSesion.addActionListener(e -> {
            new VentanaLogin().setVisible(true);
            dispose();
        });
    }

    private void exportarRutina() {
        try {
            ExportadorRutina.exportarComoTXT(GestorRutina.getRutinaActual(), "rutina_fidness.txt");
            JOptionPane.showMessageDialog(this, "La rutina se exportó correctamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No se pudo exportar la rutina.");
        }
    }
}