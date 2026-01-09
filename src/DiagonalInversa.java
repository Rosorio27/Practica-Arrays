public class DiagonalInversa {
    public static void main (String[] args) {

        int num[][] = new int[5][5];

        for(int i=0; i<5; i++) {
            for(int j=0; j<5; j++) {

                if(j+i == 4) {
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
