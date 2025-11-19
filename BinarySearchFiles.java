import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class BinarySearchFiles{

    int countFileLines(String fileName){
        File file;
        FileReader reader;
        BufferedReader bufer;
        int numLines = 0;

        try{
            file = new File("C:\\Archivos\\" + fileName);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            while ( (bufer.readLine()) != null ){
                numLines++;
            }
            reader.close();
        }catch( Exception e ) {
            System.out.println("Error al leer el archivo: " + e.toString());
        }
        return numLines;
    }

    public boolean isArraySorted(int[] array){
        for (int i = 0; i < array.length - 1; i++){
            if (array[i] > array[i + 1])
                return false;
        }
        return true;
    }

    // Búsqueda Binaria Iterativa
    public int binarySearch(int[] array, int target){
        int inicio = 0;
        int fin = array.length - 1;
        
        while (inicio <= fin){
            int medio = inicio + (fin - inicio) / 2;
            
            // Verificar si el target está en el medio
            if (array[medio] == target)
                return medio;
            
            // Si target es mayor, ignorar mitad izquierda
            if (array[medio] < target)
                inicio = medio + 1;
            
            // Si target es menor, ignorar mitad derecha
            else
                fin = medio - 1;
        }

        return -1;
    }

    // Búsqueda Binaria Recursiva
    public int binarySearchRecursive(int[] array, int target, int inicio, int fin){
        // Caso base: elemento no encontrado
        if (inicio > fin)
            return -1;
        
        int medio = inicio + (fin - inicio) / 2;

        if (array[medio] == target)
            return medio;
        
        // Si target es menor, buscar en mitad izquierda
        if (array[medio] > target)
            return binarySearchRecursive(array, target, inicio, medio - 1);
        
        // Si target es mayor, buscar en mitad derecha
        return binarySearchRecursive(array, target, medio + 1, fin);
    }

    // Sobrecarga para facilitar llamada recursiva
    public int binarySearchRecursive(int[] array, int target){
        return binarySearchRecursive(array, target, 0, array.length - 1);
    }

    public int[] fileToIntArray(String fileName){
        File file;
        FileReader reader;
        BufferedReader bufer;
        String linea;
        int[] array = null;
        int i = 0;
        int t;
        
        try{
            t = countFileLines(fileName);
            array = new int[t];
            file = new File("C:\\Archivos\\" + fileName);
            reader = new FileReader(file);
            bufer = new BufferedReader(reader);
            
            while ( (linea = bufer.readLine()) != null ){
                array[i] = Integer.parseInt(linea);
                i++;
            }
            reader.close();
        } catch( Exception e){
            System.out.println("Error al leer el archivo: " + e.toString());
        }
        return array;
    }

    // Resultados de búsqueda a archivo
    public void writeSearchResultToFile(String fileName, int target, int resultado, int[] array){
        FileWriter file;
        PrintWriter writer;
        
        try{
            file = new FileWriter("c:\\Archivos\\" + fileName);
            writer = new PrintWriter(file);
            System.out.println("--------------------------------");
            System.out.println("   RESULTADO DE BÚSQUEDA BINARIA");
            writer.println("Número buscado: " + target);
            
            if (resultado != -1){
                System.out.println("Estado: ENCONTRADO");
                System.out.println("Posición en el arreglo: " + resultado);
                System.out.println("Valor en esa posición: " + array[resultado]);
            } else {
                writer.println("Estado: NO ENCONTRADO");
                writer.println("El número no existe en el arreglo");
            }
            
            writer.println("------------------------------------");
            file.close();
        } catch ( Exception e) {
            System.out.println("Error al crear el archivo: " + e.toString());
        }
    }

}