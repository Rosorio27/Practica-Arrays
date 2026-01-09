import java.util.Scanner;

public class SumarColumnas {
    public static void main(String[] args) {

        int num[][] = new int[3][3];

        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                num[i][j] = (int)(Math.random() * 101);
                System.out.print("  "+num[i][j]);
            }
            System.out.println();
        }

        for (int j=0; j<3; j++) {
            int suma = 0;

            for (int i=0; i<3; i++) {
                suma += num[i][j];
            }
            System.out.println("Suma Columna " + j + ": " + suma);
        }

    }
}
