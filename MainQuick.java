import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class MainQuick {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Iniciando MainQuick...");
        
        String rutaEntrada = "C:\\trabajosgaby\\1 Quick sort\\datos.txt";
        String carpetaSalida = "C:\\trabajosgaby\\1 Quick sort\\DatosOrdenados";
        
        MetodoQuick logica = new MetodoQuick();
        
        ArrayList<Integer> misDatos = logica.obtenerDatos(rutaEntrada);
        
        System.out.println("Datos cargados:");
        logica.verLista(misDatos);
        
        System.out.println("Procesando ordenamiento...");
        logica.ejecutarOrdenamiento(misDatos);
        
        System.out.println("Resultado final:");
        logica.verLista(misDatos);
        
        File directorio = new File(carpetaSalida);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        System.out.print("Nombre del archivo para guardar (ej: salida.txt): ");
        String nombreArchivo = entrada.nextLine();
        
        String rutaCompleta = carpetaSalida + "\\" + nombreArchivo;
        
        logica.guardarArchivo(rutaCompleta, misDatos);
        
        System.out.println("Archivo guardado en: " + rutaCompleta);
        System.out.println("Terminado.");
        
        entrada.close();
    }
}