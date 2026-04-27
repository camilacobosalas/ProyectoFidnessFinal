
import java.util.ArrayList;

public class Rutina {
    private String nombreRutina;
    private String fechaCreacion;
    private ArrayList<Ejercicio> ejercicios;

    public Rutina(String nombreRutina, String fechaCreacion) {
        this.nombreRutina = nombreRutina;
        this.fechaCreacion = fechaCreacion;
        this.ejercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio e) {
        ejercicios.add(e);
    }

    public boolean quitarEjercicio(int idEjercicio) {
        for (int i = 0; i < ejercicios.size(); i++) {
            if (ejercicios.get(i).getId() == idEjercicio) {
                ejercicios.remove(i);
                return true;
            }
        }
        return false;
    }

    public String listarRutina() {
        String texto = "Rutina: " + nombreRutina + "\nFecha: " + fechaCreacion + "\n\n";

        for (Ejercicio e : ejercicios) {
            texto += "- " + e.getNombre() + " (" + e.getTipo() + ")\n";
        }

        if (ejercicios.isEmpty()) {
            texto += "No hay ejercicios agregados todavía.";
        }

        return texto;
    }
}