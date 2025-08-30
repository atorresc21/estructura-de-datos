
package javaapplication2;

public class GrafoMatriz {
    public static void main(String[] args) {
        int n = 5; // número de nodos

        // Crear matriz NxN inicializada en 0
        int[][] matriz = new int[n][n];

        // Agregar aristas (grafo no dirigido)
        matriz[0][1] = matriz[1][0] = 1;
        matriz[0][4] = matriz[4][0] = 1;
        matriz[1][2] = matriz[2][1] = 1;
        matriz[2][3] = matriz[3][2] = 1;
        matriz[3][4] = matriz[4][3] = 1;

        // Imprimir la matriz
        System.out.println("Matriz de adyacencia:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}

