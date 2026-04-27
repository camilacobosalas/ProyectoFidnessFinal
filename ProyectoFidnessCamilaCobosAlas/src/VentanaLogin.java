
import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    public VentanaLogin() {
        setTitle("FIDNESS LOGIN");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Ingreso al sistema Fidness", SwingConstants.CENTER);
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new GridLayout(2, 2, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelCentro.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panelCentro.add(txtUsuario);

        panelCentro.add(new JLabel("Contraseña:"));
        txtContrasena = new JPasswordField();
        panelCentro.add(txtContrasena);

        add(panelCentro, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        JButton btnIngresar = new JButton("Ingresar");
        JButton btnSalir = new JButton("Salir");

        panelBotones.add(btnIngresar);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);

        btnIngresar.addActionListener(e -> ingresar());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        Usuario usuarioValido = PersistenciaUsuarios.validarIngreso(usuario, contrasena);

        if (usuarioValido == null) {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.");
        } else {
            GestorEjercicios.cargarEjerciciosBase();
            VentanaMenu menu = new VentanaMenu(usuarioValido);
            menu.setVisible(true);
            dispose();
        }
    }
}