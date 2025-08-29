
package javaapplication9;


public class NewClass {
    public static void main(String[] args) {
        GrafoLista grafo = new GrafoLista();
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");
        grafo.mostrarGrafo();
    }
    
}
