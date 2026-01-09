public class Fusion3vectores {
    public static void main(String[] args) {

        int a[] = new int[5];
        int b[] = new int[5];

        for (int i = 0; i < 5; i++){
            a[i] = i*2;
            System.out.print(a[i]+" ");
        }
        System.out.println();

        for (int J = 0; J < 5; J++){
            b[J] = J*3;
            System.out.print(b[J]+" ");
        }

        System.out.println();

       int c[] = new int[a.length+ b.length];

        for (int i = 0; i < a.length; i++){
            c[i] = a[i];
        }

        for (int i = 0; i< b.length; i++){
            c[a.length+i] = b[i];
        }

        for (int i = 0; i< c.length; i++){
            System.out.print(c[i]+" ");
        }
    }
}
