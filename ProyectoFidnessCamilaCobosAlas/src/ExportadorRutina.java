
import java.io.FileWriter;
import java.io.PrintWriter;

public class ExportadorRutina {
    public static void exportarComoTXT(Rutina rutina, String rutaArchivo) throws Exception {
        PrintWriter pw = new PrintWriter(new FileWriter(rutaArchivo));
        pw.println(rutina.listarRutina());
        pw.close();
    }
}