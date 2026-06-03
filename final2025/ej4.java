public class ej4 {
    /* 
    Dadad una colección de elementos de tamaño fijo almacenada en un arregglo.
    Si se desea ordenar una colección de elementos teniendo presente el costo de dicho ordenamiento.
    ¿Cuáles serían las consideraciones a tener en cuenta a la hora de elegir entre un algoritmo MergeSort
    y Quicksort para ordenar la colección?
    Ejemplifique mediante los casos/ejemplos que considere adecuados para describir cada algoritmo
    */
   public static void main(String[] args) {
        int[] arr1 = { 1,2,3,4,8,9};
        int[] arr2 = { 1,2,3,4,8,9};
        printArray(arr1);
        MergeSort(arr1, 0, arr1.length-1);
        printArray(arr1);
        QuickSort(arr2, 0, arr2.length-1);
        printArray(arr2);


    }

    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    /*
    ¿Por que se llama QUICKSORT?
    QUICK → rapido & Sort → ordenar
    Es un algoritmo que basandose en un pivote va ordenando parcialmente un arreglo.
    en el peor caso O(n²). → podría agarrar siempre como pivote el elemento último del arreglo y tardar el doble del total.
    PERO, en la práctica suele ser más rápido, aunque teóricamente tenga un peor caso peor.
    ADEMAS de que no usa estructuras auxiliares por lo tanto no ocupa tanta memoria.
    es In-place → ordena dentro de la estructura existente.
    
    - QUICKSORT: Rapidez promedio, memoria O(log n), peor caso O(n²)
    - MERGESORT: Estabilidad, O(n log n) siempre, memoria O(n)


    Esqueleto conceptual
    quicksort(arreglo) {

        1. elegir pivote

        2. particionar

        3. quicksort(izquierda)
        4. quicksort(derecha)
    }
     */
    public static void QuickSort(int[] arr, int ini, int fin) {
        if (ini < fin) {

            //particionar el arreglo en dos partes, menor y mayor.
            int pi = particionar(arr, ini, fin);

            //ordenar recursivamente las dos partes
            QuickSort(arr, ini, pi - 1);
            QuickSort(arr, pi + 1, fin);
        }
    }
    private static int particionar(int[] arr, int ini, int fin) {
        int pivot = arr[fin]; //pivote siempre el ultimo elemento
        int i = (ini - 1); //indice del elemento mas pequeño y es -1 al principio

        // recorre el arreglo y compara cada elemento con el pivote.
        for (int j = ini; j <= fin - 1; j++) {
            if (arr[j] < pivot) {
                i++; //nunca es menos -1 si entra
                //swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        //swap → para dejar el pivot en su lugar correcto.
        int temp = arr[i+1];
        arr[i+1] = arr[fin];
        arr[fin] = temp;

        return (i + 1);
    }
    /*
    ¿Por que MERGESORT?
    Merge → mezclar & Sort → ordenar
    divide y vencerás, el arreglo se divide en mitades hasta llegar a arreglos de tamaño 1 o 0 faciles de manejar porque ya están ordenados. 
    Luego se van combinando (merge) para formar un arreglo ordenado completo.
    complejidad de O(n log n) en el peor caso, lo que lo hace adecuado para ordenar grandes conjuntos.

    10^5 = 100.000 → log10(100.000) = 5
    2^5 = 32 → log2(32) = 5
    #En algoritmos hablamos de log₂ (binario) porque es el que se relaciona con la división en mitades.

    Suponé que tenes 5 elementos, y la complejidad es O(n log n)
    n = 5 entonce O(5 log2(5)) == 2^x = 5 (osea x = log2(5) = 2.32)
    n puede ser cualquier número.

    public void prueba(int n) {

        if (n == 0)
            return;

        System.out.println("ANTES " + n);

        prueba(n - 1);

        System.out.println("DESPUES " + n);
    }
    PILA=
    1. prueba(5) → imprime "ANTES 5" → llama a prueba(4)
    2. prueba(4) → imprime "ANTES 4" → llama a prueba(3)
    3. prueba(3) → imprime "ANTES 3" → llama a prueba(2)
    4. prueba(2) → imprime "ANTES 2" → llama a prueba(1)
    5. prueba(1) → imprime "ANTES 1" → llama a prueba(0)
    6. prueba(0) → no hace nada (caso base)

    */

    public static void MergeSort(int[] arr, int ini, int fin) {
        //si tiene 1 elemento o menos ya esta ordenado (lista.size() <= 1)
        if (ini >= fin)
            return;

        //dividir en dos (hasta llegar a lista.size() <= 1))
        int mid = ini + (fin - ini) / 2; //puede ser impar
        
        //recursividad
        MergeSort(arr, ini, mid); // se ordena la mitad izquierda
        MergeSort(arr, mid + 1, fin); // se ordena la mitad derecha

        //¿cuando ocurre esto? cuando fin es mayor a inicio. 
        merge(arr, ini, mid, fin);
    }
    private static void merge(int[] arr, int inicio, int medio, int fin) {

        // se crea un arreglo auxiliar para ir creando un resultado parcial ordenado.
        int[] aux = new int[fin - inicio + 1];

        int i = inicio; // ¿por que no usar inicio? 
        int j = medio + 1;
        int k = 0; //¿que es? es el indice del arreglo auxiliar, se va incrementando a medida que se van agregando elementos al arreglo auxiliar.

        // se comparan los elementos de ambas mitades y se van agregando al arreglo auxiliar en orden
        while (i <= medio && j <= fin) {

            //condicion de ordenamiento
            if (arr[i] <= arr[j])
                aux[k++] = arr[i++];
            else
                aux[k++] = arr[j++];
        }

        // si quedan elementos en la mitad izquierda, se agregan al arreglo auxiliar
        while (i <= medio)
            aux[k++] = arr[i++];

        // si quedan elementos en la mitad derecha, se agregan al arreglo auxiliar
        while (j <= fin)
            aux[k++] = arr[j++];

        // se copia el arreglo auxiliar de vuelta al arreglo original
        for (int x = 0; x < aux.length; x++)
            arr[inicio + x] = aux[x];
    }
}