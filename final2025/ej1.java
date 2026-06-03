import java.util.ArrayList;
import java.util.List;

public class ej1 {
    /*
    ¿por que DFS y no BFS?
    DFS porque queremos encontrar un ciclo, no necesariamente el mas corto.
    Con BFS encontramos el ciclo mas corto porque construye varias ramas a la vez (por niveles).
    Aca importa encontrar un ciclo no importa de cuanto.
    */

    public static final int N = 5;

    public static void main(String[] args) {
        List<Integer>[] grafo = new ArrayList[N];
        completarGrafo(grafo);

        List<Integer> resultado = encontrarCiclo(grafo);
        System.out.println("Ciclo: " + resultado);
    }

    public static List<Integer> encontrarCiclo(List<Integer>[] grafo) {
        //1. se crean las tres List: terminados, camino y resultado.
        List<Integer> visitados = new ArrayList<>(); // a. visitados: es permanente, solo crece. Es el historial de la busqueda.
        List<Integer> camino     = new ArrayList<>(); // b. camino: es el recorrido actual, se arma y desarma como una pila.
        List<Integer> resultado  = new ArrayList<>(); // c. resultado: donde guardamos los vertices que forman el ciclo, en este caso 0, 1, 3.

        // 2. Conteamos por los vertices del grafo buscando ciclos con dfs.
        // es una funcion recursiva que se llama a si misma avanzando por cada rama.
        for (int i = 0; i < N; i++) {
            if (!visitados.contains(i)) {
                dfs(i, visitados, camino, resultado, grafo);
            }
        }
        return resultado;
    }

    private static void dfs(int v, List<Integer> visitados,
                                List<Integer> camino,
                                List<Integer> resultado,
                                List<Integer>[] grafo) {
        // 3. si ya encontramos el ciclo no hace falta seguir buscando                            
        if(resultado.size() > 0) return;
        
        //4. construir una respuesta parcial. (parcial porque no sabemos si funciona y al final hacemos un backtrack)
        camino.add(v);

        //5. vamos a cada vertice al que apunta v.
        for (int vecino : grafo[v]) {
            //6. si el vecino ya esta en el camino actual, significa que encontramos el ciclo.
            if (camino.contains(vecino)) {
                int inicio = camino.indexOf(vecino);
                resultado.addAll(camino.subList(inicio, camino.size()));
                return;
            }
            //7. si el vecino no fue explorado, seguimos ese camino
            if (!visitados.contains(vecino)) {
                dfs(vecino, visitados, camino, resultado, grafo);
            }
        }

        //8. al terminar la iteración si no se encontró resultado se agrega v 
        // a visitados para no repetir exploración futura.
        visitados.add(v);

        //9. backtrack, lo saca del camino actual (el vertice actual).
        //IMPORTANTE: recorda la pila, al terminar esta funcion recursiva vuelve a la anterior, 
        // por lo que va a eliminar toda la rama del camino.
        camino.remove(camino.size() - 1);
    }
    
    public static void completarGrafo(List<Integer>[] grafo) {
        for (int i = 0; i < N; i++) {
            grafo[i] = new ArrayList<>();
        }
        grafo[0].add(3);
        grafo[1].add(0);
        grafo[1].add(2);
        grafo[3].add(1);
        grafo[3].add(2);
        grafo[4].add(0);
    }
}