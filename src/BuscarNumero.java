import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {

        int num[][] = new int[3][3];
        Scanner lr = new Scanner(System.in);

        for (int i=0; i<num.length; i++){
            for (int j=0; j<num[i].length; j++){
                num[i][j] = (int)(Math.random() * 4);
            }
        }

        for (int i=0; i<num.length; i++){
            for (int j=0; j<num[i].length; j++){
                System.out.print(" "+num[i][j]);
            }
        }

        System.out.print("\nDigite um numero: ");
        int num1 = lr.nextInt();

        int contador = 0;

        for (int i=0; i<num.length; i++){
            for (int j=0; j<num[i].length; j++){

                if (num[i][j] == num1){
                    contador++;
                }
            }
        }

        System.out.print("El numero "+num1+" fue encontrado "+contador+ " veces");
    }
}
