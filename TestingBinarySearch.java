import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestingBinarySearch{

    public static void printIntArray(int[] array){
        System.out.println("\n--- Arreglo de Números Ordenados ---");
        for (int i = 0; i < array.length; i++)
            System.out.println("[" + i + "] = " + array[i]);
        System.out.println("--------------------------\n");
    }

    public static void main(String[] args) throws IOException{
        BinarySearchFiles bsFiles = new BinarySearchFiles();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        int[] numeros;
        int target;

        System.out.println("--------------------------------------");
        System.out.println("PROGRAMA DE BÚSQUEDA BINARIA EN NÚMEROS");
        
        // Leer archivo de entrada
        System.out.print("\nEscribe el nombre del archivo a leer: ");
        fileName = bufer.readLine();
        numeros = bsFiles.fileToIntArray(fileName);
        
        // Mostrar arreglo
        System.out.println("\n* ARREGLO DE NÚMEROS *");
        printIntArray(numeros);
        
        // Verificar si está ordenado
        if (!bsFiles.isArraySorted(numeros)){
            System.out.println("¡ADVERTENCIA! El arreglo NO está ordenado.");
            System.out.println("La búsqueda binaria requiere un arreglo ordenado.");
            System.out.println("Los resultados pueden ser incorrectos.\n");
        } else {
            System.out.println(" El arreglo está ordenado correctamente.\n");
        }
    }
}