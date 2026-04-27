
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        
         System.out.println("Iniciando sistema Fidness...");
        PersistenciaUsuarios.inicializarUsuarios();

         VentanaLogin login = new VentanaLogin();
         login.setVisible(true);
     
    }
    
}