public class SumaFIilas {
    public static void main(String[] args) {

        int num[][] = new int[3][3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Fila " + i + " : ");
           for (int j = 0; j < 3; j++) {
               num[i][j] = (int)(Math.random() * 101);
               System.out.print(num[i][j]+" ");
           }
           System.out.println();
        }

        System.out.println();
        int suma;

        for (int i = 0; i < 3; i++) {
            suma = 0;
            for (int j = 0; j < 3; j++) {
                suma += num[i][j];
            }
            System.out.print(suma);
            System.out.println();
        }
    }
}
