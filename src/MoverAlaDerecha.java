import java.util.Arrays;

public class MoverAlaDerecha {
    public static void main(String[] args) {

        int numeros[] = new int[10];

        for (int i=0; i<numeros.length; i++){
            numeros[i] = (int) (Math.random() * 501);
            System.out.print(numeros[i] + " ");
        }

        int aux = numeros[9];
        for (int i=numeros.length-1; i>0; i--) {
            numeros[i] = numeros[i-1];
        }
        numeros[0] = aux;

        System.out.println();

        for (int i=0; i<numeros.length; i++){
            System.out.print(numeros[i] + " ");
        }

        }
    }
