public class MatrizAgirar90 {
    public static void main(String[] args) {

        int num[][] = new int[3][3];

        int contador = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                num[i][j] += contador++;
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" "+ num[i][j]);
            }
            System.out.println();
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                num[i][j] += contador++;
            }
        }




    }
}
