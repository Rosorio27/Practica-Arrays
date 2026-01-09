import java.util.Scanner;

public class MatrizCaracol {
    public static void main(String[] args) {

        int caracol [][] = new int[3][3];

        int  filaArriba = 0;
        int filaAbajo = 3;
        int colunaIzquierda = 0;
        int colunaDerecha = 3;

        int contador =1;

        for (int i=filaArriba; i<colunaDerecha; i++){
                caracol[0][i] = contador;
                contador++;
        }

       for (int b=filaArriba+1; b<filaAbajo; b++){
            caracol[b][2] = contador;
            contador++;
        }

        for (int b=colunaDerecha-1; b>colunaIzquierda; b--){
            caracol[2][b-1] = contador;
            contador++;
        }

        for (int b=filaArriba+1; b<filaAbajo-1; b++){
            caracol[b][0] = contador;
            contador++;
        }

        for (int b=filaArriba+1; b<colunaDerecha-1; b++){
            caracol[1][b] = contador;
            contador++;
        }


        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){
                System.out.print(caracol[i][j] + " ");
            }
            System.out.println();
        }

    }
}
