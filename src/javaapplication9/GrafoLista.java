
package javaapplication9;

import java.util.*;

public class GrafoLista {
    private final Map<String, List<String>> grafo;

    public GrafoLista() {
        grafo = new HashMap<>();
    }

    public void agregarVertice(String vertice) {
        if (!grafo.containsKey(vertice)) {
            grafo.put(vertice, new ArrayList<>());
        }
    }

    public void agregarArista(String origen, String destino) {
        if (grafo.containsKey(origen) && grafo.containsKey(destino)) {
            grafo.get(origen).add(destino);
            grafo.get(destino).add(origen); // Para grafo no dirigido
        }
    }

    public void mostrarGrafo() {
        for (Map.Entry<String, List<String>> entry : grafo.entrySet()) {
            System.out.print(entry.getKey() + ": ");
            for (String destino : entry.getValue()) {
                System.out.print(destino + " ");
            }
            System.out.println();
        }
    }

}