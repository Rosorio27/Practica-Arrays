public class FilaEspejo {
    public static void main (String [] args){

        int num[][] = new int[3][3];

        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){

                num[i][j] = i+j;
            }
        }

        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){

                System.out.print(num[i][j]+" ");
            }
            System.out.println();
        }

        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){

              int aux = num[i][3];

              num[i][3] = num[i][0];
              num[i][0] = aux;
            }
            System.out.println();
        }

        for (int i=0; i<3; i++){
            for (int j=0; j<3; j++){

                System.out.print(num[i][j]+" ");
            }
            System.out.println();
        }
    }
}
