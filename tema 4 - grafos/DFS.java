/*
Escribir un algoritmo en Java que, dado un grafo dirigido
que tiene un único ciclo y es de más de un vérticem devuelva
en una lista los vértices que integran el ciclo. No interesa
el orden de los vértices en la lista.
Por ejemplo, si se invoca dicho algoritmo con el siguiente grafo,
debe devolver (0. 1. 3.)

¿por que DFS?
*/

import java.util.ArrayList;
import java.util.List;

public class DFS {
    public static final int N = 5;

    public static void main(String[] args) {
        List<Integer>[] grafo = new ArrayList[N];
        completarGrafo(grafo);

        List<Integer> resultado = encontrarCiclo(grafo);
        System.out.println("Ciclo: " + resultado);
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

    public static List<Integer> encontrarCiclo(List<Integer>[] grafo) {
        List<Integer> terminados = new ArrayList<>(); // permanente: ya exploramos todo desde acá
        List<Integer> camino     = new ArrayList<>(); // temporal: el recorrido actual
        List<Integer> resultado  = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            if (!terminados.contains(i)) {
                dfs(i, terminados, camino, resultado, grafo);
            }
        }
        return resultado;
    }

    private static void dfs(int v, List<Integer> terminados,
                                List<Integer> camino,
                                List<Integer> resultado,
                                List<Integer>[] grafo) {
        if(resultado.size() > 0) return; // ya encontramos el ciclo, no hace falta seguir buscando
                
        camino.add(v);

        for (int vecino : grafo[v]) {
            if (camino.contains(vecino)) {
                // está en el recorrido actual: ciclo encontrado
                int inicio = camino.indexOf(vecino);
                resultado.addAll(camino.subList(inicio, camino.size()));
                return;
            }
            if (!terminados.contains(vecino)) {
                dfs(vecino, terminados, camino, resultado, grafo);
            }
        }

        // terminamos de explorar v para siempre
        terminados.add(v);
        camino.remove(camino.size() - 1);
    }
}
/*
    1. se crean las tres List: terminados, camino y resultado.
        a. terminados: es permanente, solo crece. Es el historial de la busqueda.
        b. camino: es el recorrido actual, se arma y desarma como una pila.
        c. resultado: donde guardamos los vertices que forman el ciclo, en este caso 0, 1, 3.

    2. Conteamos por los vertices del grafo buscando ciclos con dfs.
    una funcion recursiva que se llama a si misma avanzando por cada rama.

    3. El apartado estipula un unico ciclo asique si resultados se rellena significa que hay por lo menos un ciclo "if(resultado.size() > 0) return;".
    4. lo segundo que hace dfs es agregar v al camino actual: "camino.add(v)". Va construyendo una respuesta parcial.
    5. luego va a cada vecino, es decir a cada vertice al que apunta v.
    6. Pregunda dos cosas:
        a. "if (camino.contains(vecino))" ¿esta el vecino en el camino actual? si la respuesta es SI significa que encontro el ciclo.

        b. "if (!terminados.contains(vecino))" ¿el vecino ya fue explorado completamente? si NO fue explorado, SE VUELVE A LLAMAR: dfs(vecino, ...)
    
    7. Al terminar la iteración por la rama del vertice, si no se encontró resultado se agrega v a terminados: "terminados.add(v)" para no repetir exploración en el futuro.

    8. camino.remove(camino.size() - 1); lo saca del camino actual (el vertice actual).
    IMPORTANTE: como todo funciona como una pila, al terminar este dfs vuelve al dfs anterior, por lo que va a eliminar toda la rama del camino.

*/