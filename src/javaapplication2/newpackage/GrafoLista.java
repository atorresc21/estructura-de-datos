package javaapplication2.newpackage;
import java.util.*;

public class GrafoLista {
    private final Map<String, List<String>> grafo;

    public GrafoLista() {
        grafo = new HashMap<>();
    }

    // Agregar un vértice
    public void agregarVertice(String vertice) {
        grafo.putIfAbsent(vertice, new ArrayList<>());
    }

    // Agregar una arista (grafo no dirigido)
    public void agregarArista(String origen, String destino) {
        // Si los vértices no existen, primero se crean
        agregarVertice(origen);
        agregarVertice(destino);

        grafo.get(origen).add(destino);
        grafo.get(destino).add(origen);
    }

    // Mostrar lista de adyacencia
    public void mostrarGrafo() {
        for (String vertice : grafo.keySet()) {
            System.out.println(vertice + " -> " + grafo.get(vertice));
        }
    }

    // Método principal para probar
    public static void main(String[] args) {
        GrafoLista grafo = new GrafoLista();

        // Grafo: A–B, A–C, B–D
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");

        // Mostrar resultado
        System.out.println("Lista de adyacencia del grafo:");
        grafo.mostrarGrafo();
    }
}


