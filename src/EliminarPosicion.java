import java.util.Scanner;

public class EliminarPosicion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num [] = new int[10];

        for(int j=0;j<10;j++){
           num[j]=(int)(Math.random()*101);
           System.out.print(num[j]+" ");
        }

        System.out.println("Ingresa la posicion que desea eliminar: ");
        int posicion = sc.nextInt();

        for (int j=posicion;j< num.length-1;j++){
            num[j]=num[j+1];
        }

        for(int j=0;j<num.length-1;j++){
            System.out.print(num[j]+" ");
        }

    }
}
