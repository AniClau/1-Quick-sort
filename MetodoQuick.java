import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class MetodoQuick {

    public ArrayList<Integer> obtenerDatos(String direccion) {
        ArrayList<Integer> numeros = new ArrayList<>();
        
        try {
            FileReader archivo = new FileReader(direccion);
            BufferedReader buffer = new BufferedReader(archivo);
            
            String linea = buffer.readLine();
            
            if (linea != null) {
                String[] arreglo = linea.split(" ");
                
                for (String num : arreglo) {
                    numeros.add(Integer.parseInt(num));
                }
            }
            buffer.close();
            
        } catch (Exception e) {
            System.out.println("Fallo en la lectura del archivo");
        }
        
        return numeros;
    }

    public void verLista(ArrayList<Integer> lista) {
        System.out.println(lista);
    }
}