import java.util.Scanner;

public class DiagonalPrincipal1 {
    public static void main(String[] args) {

        int num[][] = new int[5][5];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == j) {
                    num[i][j] = 1;
                }else{
                   num[i][j] = 0;
                }
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }
    }
}
