/*
Escribir un algoritmo en Java que, dado un grafo NO dirigido y sin pesos,
devuelva la minima cantidad de aristas para llegar desde un vertice origen
hasta un vertice destino. Si no existe camino, devolver -1.

Por ejemplo, si se invoca dicho algoritmo con el siguiente grafo:
0 - 1, 0 - 2, 1 - 3, 2 - 3, 3 - 4
y se pregunta el camino minimo de 0 a 4, debe devolver 3.
(0→1→3→4 o 0→2→3→4, ambos tienen 3 aristas)

¿por que BFS y no DFS?
Porque BFS recorre el grafo por capas, es decir, primero visita todos los
vertices a distancia 1, luego a distancia 2, y asi. Eso garantiza que el
primer camino que encuentra hasta el destino es el mas corto. DFS en cambio
va hasta el fondo por un camino sin importar si es el mas corto, por lo que
podria encontrar un camino largo antes que uno corto.
*/

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS {
    public static final int N = 5;

    public static void main(String[] args) {
        List<Integer>[] grafo = new ArrayList[N];
        completarGrafo(grafo);

        int resultado = caminoMinimo(0, 4, grafo);
        System.out.println("Distancia minima: " + resultado);
    }

    public static void completarGrafo(List<Integer>[] grafo) {
        for (int i = 0; i < N; i++) {
            grafo[i] = new ArrayList<>();
        }
        // no dirigido: cada arista se agrega en los dos sentidos
        grafo[0].add(1); grafo[1].add(0);
        grafo[0].add(2); grafo[2].add(0);
        grafo[1].add(3); grafo[3].add(1);
        grafo[2].add(3); grafo[3].add(2);
        grafo[3].add(4); grafo[4].add(3);
    }

    public static int caminoMinimo(int origen, int destino, List<Integer>[] grafo) {
        List<Integer> visitados = new ArrayList<>();
        Queue<Integer> cola = new LinkedList<>();
        int resultados = 0;

        bfs(origen, destino, grafo, visitados, cola);

        if(resultados > 0) return resultados;

        return -1; // no existe camino
    }
    private static void bfs(int inicio, int destino, List<Integer>[] grafo, List<Integer> visitado, Queue<Integer> cola) {

        visitado.add(inicio);
        cola.add(inicio);

        while (!cola.isEmpty()) {
            int v = cola.poll();           // saco el primero

            for (int vecino : grafo[v]) {
                if (!visitado.contains(vecino)) {
                    visitado.add(vecino); // marco como visitado
                    cola.add(vecino);      // agrego al final
                }
            }
        }
    }
}