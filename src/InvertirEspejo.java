public class InvertirEspejo {
    public static void main (String[] args){

        int numeros[] = new int[10];

        for (int i=0; i<numeros.length; i++){
            numeros[i] = (int) (Math.random() * 101);
            System.out.print(numeros[i] + " ");
        }

        for (int i=0; i<numeros.length/2; i++){
            int aux  = numeros[i];
            numeros[i] = numeros[numeros.length-i-1];
            numeros[numeros.length-i-1] = aux;
        }
        System.out.println();

        for (int i=0; i<numeros.length; i++){
            System.out.print(numeros[i] + " ");
        }
    }
}
