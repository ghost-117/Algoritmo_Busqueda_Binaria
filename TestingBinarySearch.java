import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestingBinarySearch{

    public static void printIntArray(int[] array){
        System.out.println("\n--- Arreglo de Números ---");
        for (int i = 0; i < array.length; i++)
            System.out.println("[" + i + "] = " + array[i]);
        System.out.println("--------------------------\n");
    }

    public static void main(String[] args) throws IOException{
        BinarySearchFiles bsFiles = new BinarySearchFiles();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        String fileNameOut;
        int[] numeros;
        int target;
        int resultado;
        String opcion;

        System.out.println("=============================================");
        System.out.println("   PROGRAMA BÚSQUEDA BINARIA EN NÚMEROS     ");
        System.out.println("=============================================");
        
        // Leer archivo de entrada
        System.out.print("\nEscribe el nombre del archivo a leer: ");
        fileName = bufer.readLine();
        numeros = bsFiles.fileToIntArray(fileName);
        
        // Mostrar arreglo
        System.out.println("\n*** ARREGLO DE NÚMEROS ***");
        printIntArray(numeros);
        
        // Verificar si está ordenado
        if (!bsFiles.isArraySorted(numeros)){
            System.out.println("¡ADVERTENCIA! El arreglo NO está ordenado.");
            System.out.println("La búsqueda binaria requiere un arreglo ordenado.");
            System.out.println("Los resultados pueden ser incorrectos.\n");
        } else {
            System.out.println("✓ El arreglo está ordenado correctamente.\n");
        }
        
        // Solicitar número a buscar
        System.out.print("Ingresa el número que deseas buscar: ");
        target = Integer.parseInt(bufer.readLine());
        
        // Elegir método de búsqueda
        System.out.println("\n--- Métodos de Búsqueda Disponibles ---");
        System.out.println("1. Búsqueda Binaria Iterativa");
        System.out.println("2. Búsqueda Binaria Recursiva");
        System.out.print("Elige una opción (1 o 2): ");
        opcion = bufer.readLine();
        
        // Realizar búsqueda según opción
        System.out.println("\n>>> Aplicando Búsqueda Binaria...");
        
        if (opcion.equals("1")){
            System.out.println(">>> Método: ITERATIVO");
            resultado = bsFiles.binarySearch(numeros, target);
        } else {
            System.out.println(">>> Método: RECURSIVO");
            resultado = bsFiles.binarySearchRecursive(numeros, target);
        }
        
        // Mostrar resultado
        System.out.println("\n========================================");
        System.out.println("          RESULTADO DE BÚSQUEDA         ");
        System.out.println("========================================");
        System.out.println("Número buscado: " + target);
        
        if (resultado != -1){
            System.out.println("Estado: ✓ ENCONTRADO");
            System.out.println("Posición en el arreglo: [" + resultado + "]");
            System.out.println("Valor en esa posición: " + numeros[resultado]);
            System.out.println("\nEl número " + target + " existe en el arreglo.");
        } else {
            System.out.println("Estado: ✗ NO ENCONTRADO");
            System.out.println("El número " + target + " NO existe en el arreglo.");
        }

        
        // Guardar resultado en archivo
        System.out.print("\n¿Deseas guardar el resultado en un archivo? (s/n): ");
        opcion = bufer.readLine();
        
        if (opcion.equalsIgnoreCase("s")){
            System.out.print("Escribe el nombre del archivo de salida: ");
            fileNameOut = bufer.readLine();
            bsFiles.writeSearchResultToFile(fileNameOut, target, resultado, numeros);
            System.out.println("\n¡Resultado guardado exitosamente!");
            System.out.println("Ubicacion: C:\\archivos\\" + fileNameOut);
        }
    }
}