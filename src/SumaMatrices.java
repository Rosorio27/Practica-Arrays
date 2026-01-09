public class SumaMatrices {
    public static void main(String[] args) {

        int numA [][] = new int[3][3];
        int numB[][] = new int[3][3];
        int numC[][] = new int[3][3];

        for (int i=0; i<3; i++) {
            for (int j=0;j<3; j++) {
              numA[i][j] = (int) (Math.random() * 101);
              numB[i][j] = (int) (Math.random() * 101);
            }
        }

        for (int i=0; i<3; i++) {
            for (int j=0;j<3; j++) {
                numC[i][j] = numA[i][j] + numB[i][j];
            }
        }

        for (int i=0; i<3; i++) {
            for (int j=0;j<3; j++) {
              System.out.print(" "+numC[i][j]);
            }
            System.out.println();
        }

    }
}
