
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class PersistenciaUsuarios {
    private static final String NOMBRE_ARCHIVO = "usuarios_fidness.dat";

    public static void inicializarUsuarios() {
    ArrayList<Usuario> usuarios = cargarUsuarios();

    if (usuarios.isEmpty()) {
        usuarios.add(new Usuario("camila", "1234"));
        usuarios.add(new Usuario("admin", "admin"));
        guardarUsuarios(usuarios);
    }
}

    public static ArrayList<Usuario> cargarUsuarios() {
        ArrayList<Usuario> usuarios = new ArrayList<>();

        try {
            ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(NOMBRE_ARCHIVO));
            usuarios = (ArrayList<Usuario>) entrada.readObject();
            entrada.close();
        } catch (Exception e) {
            usuarios = new ArrayList<>();
        }

        return usuarios;
    }

    public static void guardarUsuarios(ArrayList<Usuario> usuarios) {
        try {
            ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(NOMBRE_ARCHIVO));
            salida.writeObject(usuarios);
            salida.close();
        } catch (Exception e) {
            System.out.println("No se pudieron guardar los usuarios.");
        }
    }

    public static Usuario validarIngreso(String usuario, String contrasena) {
        ArrayList<Usuario> usuarios = cargarUsuarios();

        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equals(usuario) && u.validarContrasena(contrasena)) {
                return u;
            }
        }

        return null;
    }
}