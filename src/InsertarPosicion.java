import java.util.Scanner;

public class InsertarPosicion {
    public static void main(String[] args) {

        int num[] = new int[11];
        Scanner sc = new Scanner(System.in);

        for (int J = 0; J < 10; J++){
            num[J] = (int) (Math.random() * 101);
            System.out.print(num[J]+" ");
        }

        System.out.println("Ingresa la posicion que desea agregar:");
        int posicion = sc.nextInt();

        System.out.println("Ingresa el valor del elemento que desea agregar:");
        int valor = sc.nextInt();

        for (int J= num.length-1; J>posicion; J--){
            num[J] = num[J-1];
        }

        num[posicion] = valor;

        for (int J = 0; J < 11; J++){
            System.out.print(num[J]+" ");
        }
    }
}
