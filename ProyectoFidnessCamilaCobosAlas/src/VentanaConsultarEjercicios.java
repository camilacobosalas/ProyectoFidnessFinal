
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class VentanaConsultarEjercicios extends JFrame {
    private JTextArea areaResultado;
    private JComboBox<TipoEjercicio> cmbFiltro;

    public VentanaConsultarEjercicios() {
        setTitle("Consultar ejercicios");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelSuperior = new JPanel();
        panelSuperior.add(new JLabel("Filtrar por tipo:"));
        cmbFiltro = new JComboBox<>(TipoEjercicio.values());
        panelSuperior.add(cmbFiltro);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnTodos = new JButton("Ver todos");

        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnTodos);

        add(panelSuperior, BorderLayout.NORTH);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscarPorTipo());
        btnTodos.addActionListener(e -> mostrarTodos());
    }

    private void buscarPorTipo() {
        TipoEjercicio tipo = (TipoEjercicio) cmbFiltro.getSelectedItem();
        ArrayList<Ejercicio> lista = GestorEjercicios.buscarPorTipo(tipo);

        areaResultado.setText("");

        for (Ejercicio e : lista) {
            areaResultado.append(e.mostrarDetalle() + "\n\n");
        }

        if (lista.isEmpty()) {
            areaResultado.setText("No hay ejercicios registrados para ese tipo.");
        }
    }

    private void mostrarTodos() {
        areaResultado.setText("");

        for (Ejercicio e : GestorEjercicios.getCatalogo()) {
            areaResultado.append(e.mostrarDetalle() + "\n\n");
        }

        if (GestorEjercicios.getCatalogo().isEmpty()) {
            areaResultado.setText("Todavía no hay ejercicios registrados.");
        }
    }
}