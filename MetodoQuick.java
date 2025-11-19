import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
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

    public void ejecutarOrdenamiento(ArrayList<Integer> lista) {
        quick(lista, 0, lista.size() - 1);
    }

    private void quick(ArrayList<Integer> lista, int izq, int der) {
        if (izq < der) {
            int indiceParticion = particionar(lista, izq, der);
            
            quick(lista, izq, indiceParticion - 1);
            quick(lista, indiceParticion + 1, der);
        }
    }

    private int particionar(ArrayList<Integer> lista, int izq, int der) {
        int pivote = lista.get(der);
        int puntero = (izq - 1);

        for (int j = izq; j < der; j++) {
            if (lista.get(j) < pivote) {
                puntero++;
                intercambio(lista, puntero, j);
            }
        }

        intercambio(lista, puntero + 1, der);
        return (puntero + 1);
    }

    private void intercambio(ArrayList<Integer> lista, int a, int b) {
        int temporal = lista.get(a);
        lista.set(a, lista.get(b));
        lista.set(b, temporal);
    }

    public void guardarArchivo(String ruta, ArrayList<Integer> lista) {
        try {
            FileWriter fw = new FileWriter(ruta);
            BufferedWriter bw = new BufferedWriter(fw);

            for (int i = 0; i < lista.size(); i++) {
                bw.write(lista.get(i) + " ");
            }
            
            bw.close();
        } catch (Exception e) {
            System.out.println("Error al guardar el archivo.");
        }
    }
}