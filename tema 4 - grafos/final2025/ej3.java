import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ej3 {
    private static final int N = cargar();
    private static final int V = cargar();

    public static void main(String[] args) {

        int[] arr = new int[N];
        for(int i = 0; i<N ; i++)
            arr[i] = i+1;

        // resultado = [[1,1,1,2], [1,2,2], [1,4], [2,3], [5]]

        List<List<Integer>> resultados = new ArrayList<>();
        backtracking(0,0, arr, new ArrayList<>(), resultados);
    
        print(resultados);
    }
    public static void backtracking(int inicio, int cant, int[] arr, List<Integer> camino, List<List<Integer>> resultados) {

        // 1. Estado actual → dato para saber dónde estás y qué podés hacer.
        int peso = calcular(camino);

        // 2. Caso base o condición de corte → cuándo se termina la recursión. (puede haber mas de 1 caso base)
        if (peso == V) {
            resultados.add(new ArrayList<>(camino));
            return;
        }

        //3. Generación de candidatos → condiciones a cumplir para poder avanzar.
        if (inicio >= arr.length) //4. poda → Descartar ramas que sabés que no pueden producir soluciones válidas. 
            return;

        if (peso + arr[inicio] <= V) { //3. Generación de candidatos → si el peso actual más el elemento en el inicio es menor o igual a V, se puede agregar el elemento al camino

            if (cant < 4) { // poda

                //5. Tomar decisión → elegir un candidato y cambiar el estado actual.
                camino.add(arr[inicio]);

                //6. Llamada recursiva → avanzar al siguiente estado con la decisión tomada.
                backtracking(inicio, cant + 1, arr, camino, resultados); // cantidad+1

                //7. backtracking → deshacer la decisión y volver al estado anterior y probar otras opciones.
                camino.remove(camino.size()-1);
            }
        }

        //6. llamada recursiva → avanzar al siguiente estado sin tomar la decisión.
        backtracking(inicio + 1, 0, arr, camino, resultados); // +1 para ir al siguiente index del arreglo
    }
    public static int calcular(List<Integer> camino) {
        int peso = 0;
        for(Integer i : camino)
            peso += i; // peso es la suma de los elementos del camino

        return peso;
    }
    public static void print(List<List<Integer>> resultados) {
        for(List<Integer> resultado : resultados) {
            System.out.print("[");
            for(Integer i : resultado)
                System.out.print(i + " ");
            System.out.println("]");
        }
    }
    public static Integer cargar() {
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }
    
}