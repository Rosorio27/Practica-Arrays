import java.util.Scanner;

public class CerosAlaDerecha {
    public static void main(String[] args) {

        int num[]=new int[10];

        for (int i=0;i<10;i++){
            num[i]=(int)(Math.random()*2);
            System.out.print(num[i]+"  ");
        }
        int positivos=0;

        for (int i=0;i<10;i++){
            if (num[i]>0){
                num[positivos]=num[i];
                positivos++;
            }
        }
        int k=0;
        System.out.println();

        for (k=positivos; k<10;k++){
            num[k]=0;
            System.out.print(num[k]+"  ");
        }

System.out.println();
        for (int i=0;i<10;i++){
            System.out.print(num[i]+"  ");
        }
    }
}
