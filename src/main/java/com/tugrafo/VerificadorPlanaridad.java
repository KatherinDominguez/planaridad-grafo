package com.tugrafo;

import org.jgrapht.Graph;
import org.jgrapht.alg.planar.BoyerMyrvoldPlanarityInspector;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

public class VerificadorPlanaridad {

    public static void main(String[] args) {
        // Crear grafo no dirigido simple
        Graph<Integer, DefaultEdge> grafo = new SimpleGraph<>(DefaultEdge.class);

        // Vértices de ejemplo 
        int[] vertices = {6, 4, 8, 9, 2};
        for (int v : vertices) {
            grafo.addVertex(v);
        }

        // Agregar aristas (solo una vez por par, JGraphT evita duplicados)
        grafo.addEdge(6, 8);
        grafo.addEdge(4, 8);
        grafo.addEdge(4, 9);
        grafo.addEdge(8, 9);
        grafo.addEdge(9, 2);

        System.out.println("Vértices: " + grafo.vertexSet());
        System.out.println("Aristas: " + grafo.edgeSet().size());

        // Aplicar algoritmo de Boyer-Myrvold
        BoyerMyrvoldPlanarityInspector<Integer, DefaultEdge> inspector =
            new BoyerMyrvoldPlanarityInspector<>(grafo);

        if (inspector.isPlanar()) {
            System.out.println("\n✅ El grafo ES PLANO.");
            // Opcional: obtener embedding
            var embedding = inspector.getEmbedding();
            System.out.println("💡 Embedding calculado.");
        } else {
            System.out.println("\n❌ El grafo NO ES PLANO.");
            var kuratowski = inspector.getKuratowskiSubdivision();
            System.out.println("📌 Subgrafo de Kuratowski: " + kuratowski.vertexSet());
        }
    }
}