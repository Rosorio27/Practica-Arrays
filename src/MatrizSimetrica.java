import java.util.Scanner;

public class MatrizSimetrica {
    public static void main(String[] args) {

        int num[][] =  {{1,2,3},{2,8,5},{3,1,3}};
        boolean esSimetrica = true;

        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num.length; j++) {

                if (num[i][j] != num[j][i]) {
                    esSimetrica = false;
                    break;
                }
            }
        }

        if (esSimetrica) {
            System.out.println("Simetrica!");
        }else{
            System.out.println("No simetrica!");
        }


    }
}