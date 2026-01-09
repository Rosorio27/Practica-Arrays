import java.util.Scanner;

public class SumaPosicionPorPosicion {
    public static void main(String[] args) {

        int v1[]= new int[10];
        int v2[]= new int[10];
        Scanner sc = new Scanner(System.in);

        for (int i=0;i<10;i++){
            v1[i]= (int) (Math.random()*101);
            v2[i]= (int) (Math.random()*101);
        }
        for (int i=0;i<10;i++){
            System.out.print(v1[i]+"  ");
        }
        System.out.println();

        for (int i=0;i<10;i++){
            System.out.print(v2[i]+"  ");
        }

        int v3[] = new int[10];
        for (int i=0;i<10;i++){
            v3[i] = v1[i]+v2[i];
        }
        System.out.println();
        for (int i=0;i<10;i++){
            System.out.print(v3[i]+"  ");
        }
    }
}
