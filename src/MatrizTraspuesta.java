import java.util.Scanner;

public class MatrizTraspuesta {
    public static void main(String[] args) {

        // 1. DIMENSIONES
        int filas = 3;
        int cols = 5;

        // Original (3 filas, 5 cols)
        int num[][] = new int[filas][cols];
        // Transpuesta (5 filas, 3 cols) -> INVERTIDAS
        int matriz[][] = new int[cols][filas];

        // 2. LLENADO (Original)
        System.out.println("--- ORIGINAL (3x5) ---");
        for (int i=0; i<filas; i++) {       // i llega a 3
            for (int j=0; j<cols; j++) {    // j llega a 5 (CORREGIDO)
                num[i][j] = (int)(Math.random()*100);
                System.out.print(num[i][j] + "\t");
            }
            System.out.println();
        }

        // 3. TRANSPOSICIÓN (La Magia)
        // Recorremos la original completa
        for (int i=0; i<filas; i++) {
            for (int j=0; j<cols; j++) {
                // LEEMOS en [i][j] -> GUARDAMOS en [j][i]
                matriz[j][i] = num[i][j];
            }
        }

        // 4. IMPRESIÓN (Transpuesta)
        System.out.println("\n--- TRASPUESTA (5x3) ---");
        // OJO: Ahora recorremos 5 filas y 3 columnas
        for (int i=0; i<cols; i++) {        // Ahora i va hasta 5
            for (int j=0; j<filas; j++) {   // Ahora j va hasta 3
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}