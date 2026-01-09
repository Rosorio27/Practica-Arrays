public class MultiplicacionMatriz {
    public static void main(String[] args) {

        int matriz1[][] = new int[3][3];
        int matriz2[][] = new int[3][3];
        int matriz3[][] = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz1[i][j] = (int) (Math.random() * 100);
                matriz2[i][j] = (int) (Math.random() * 100);
            }
        }
        System.out.println("Matriz 1");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
             System.out.print(" "+matriz1[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nMatriz 2");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" "+matriz2[i][j]);
            }
            System.out.println();
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                for (int k=0; k<3; k++) {
                matriz3[i][j] += matriz1[i][k] * matriz2[k][j];
                }
            }
        }

        System.out.println("\nMatriz 3");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" "+matriz3[i][j]);
            }
        }

    }
}
