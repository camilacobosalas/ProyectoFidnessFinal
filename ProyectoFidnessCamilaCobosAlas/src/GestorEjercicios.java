
import java.util.ArrayList;

public class GestorEjercicios {
    private static ArrayList<Ejercicio> catalogo = new ArrayList<>();

    public static void registrarEjercicio(Ejercicio e) {
        catalogo.add(e);
    }

    public static ArrayList<Ejercicio> getCatalogo() {
        return catalogo;
    }

    public static ArrayList<Ejercicio> buscarPorTipo(TipoEjercicio tipo) {
        ArrayList<Ejercicio> encontrados = new ArrayList<>();

        for (Ejercicio e : catalogo) {
            if (e.getTipo() == tipo) {
                encontrados.add(e);
            }
        }

        return encontrados;
    }

    public static Ejercicio obtenerPorId(int id) throws EjercicioNoEncontradoException {
        for (Ejercicio e : catalogo) {
            if (e.getId() == id) {
                return e;
            }
        }

        throw new EjercicioNoEncontradoException("No se encontró un ejercicio con ese ID.");
    }

    public static void cargarEjerciciosBase() {
        if (catalogo.isEmpty()) {
            registrarEjercicio(new EjercicioFuerza(
                    1, "Sentadilla", TipoEjercicio.PIERNA,
                    "Coloque los pies al ancho de los hombros, baje con la espalda recta y suba controlado.",
                    "Cuádriceps", 4));

            registrarEjercicio(new EjercicioFuerza(
                    2, "Remo con mancuerna", TipoEjercicio.ESPALDA,
                    "Incline ligeramente el torso y lleve la mancuerna hacia el abdomen.",
                    "Espalda", 3));

            registrarEjercicio(new EjercicioCardio(
                    3, "Caminata rápida", TipoEjercicio.CARDIO,
                    "Caminar a ritmo constante manteniendo buena postura.",
                    "Cardio general", 20));
        }
    }
}