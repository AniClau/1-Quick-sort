import java.util.ArrayList;

public class MainQuick {

    public static void main(String[] args) {
        System.out.println("Iniciando MainQuick...");
        
        String ruta = "C:\\trabajosgaby\\1 Quick sort\\datos.txt";
        
        MetodoQuick logica = new MetodoQuick();
        
        ArrayList<Integer> misDatos = logica.obtenerDatos(ruta);
        
        System.out.println("Datos cargados:");
        logica.verLista(misDatos);
        
        System.out.println("Terminado.");
    }
}