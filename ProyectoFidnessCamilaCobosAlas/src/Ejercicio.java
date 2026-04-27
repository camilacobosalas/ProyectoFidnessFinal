
public abstract class Ejercicio implements Detallable {
    protected int id;
    protected String nombre;
    protected TipoEjercicio tipo;
    protected String descripcionEjecucion;
    protected String musculoPrincipal;

    public Ejercicio() {
    }

    public Ejercicio(int id, String nombre, TipoEjercicio tipo, String descripcionEjecucion, String musculoPrincipal) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcionEjecucion = descripcionEjecucion;
        this.musculoPrincipal = musculoPrincipal;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public TipoEjercicio getTipo() {
        return tipo;
    }
}