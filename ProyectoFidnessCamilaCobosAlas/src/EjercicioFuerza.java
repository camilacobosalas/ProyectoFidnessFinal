
public class EjercicioFuerza extends Ejercicio {
    private int series;

    public EjercicioFuerza(int id, String nombre, TipoEjercicio tipo, String descripcionEjecucion, String musculoPrincipal, int series) {
        super(id, nombre, tipo, descripcionEjecucion, musculoPrincipal);
        this.series = series;
    }

    @Override
    public String mostrarDetalle() {
        return "ID: " + id
                + "\nNombre: " + nombre
                + "\nTipo: " + tipo
                + "\nMúsculo principal: " + musculoPrincipal
                + "\nSeries recomendadas: " + series
                + "\nCómo se ejecuta: " + descripcionEjecucion;
    }
}