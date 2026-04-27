
public class EjercicioCardio extends Ejercicio {
    private int duracionMinutos;

    public EjercicioCardio(int id, String nombre, TipoEjercicio tipo, String descripcionEjecucion, String musculoPrincipal, int duracionMinutos) {
        super(id, nombre, tipo, descripcionEjecucion, musculoPrincipal);
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String mostrarDetalle() {
        return "ID: " + id
                + "\nNombre: " + nombre
                + "\nTipo: " + tipo
                + "\nMúsculo principal: " + musculoPrincipal
                + "\nDuración sugerida: " + duracionMinutos + " minutos"
                + "\nCómo se ejecuta: " + descripcionEjecucion;
    }
}