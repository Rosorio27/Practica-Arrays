import java.util.Scanner;

public class IntercambiarFilas {
    public static void main(String[] args) {

        int num[][] = new int[3][3];

        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){
                num[i][j] = (int)(Math.random()*101);
            }
        }


        for (int i=0; i<3; i++){
            System.out.print("Fila "+(i+1)+":");
            for (int j=0; j<3; j++){
                System.out.print(" "+num[i][j]);
            }
            System.out.println();
        }
        System.out.println();
        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){
                int aux = num[0][j];
                num[0][j] = num[1][j];
                num[1][j] = aux;
            }
        }

        for (int i=0; i<3; i++){
            System.out.print("Fila "+(i+1)+":");
            for (int j=0; j<3; j++){
                System.out.print(" "+num[i][j]);
            }
            System.out.println();
        }
    }
}
