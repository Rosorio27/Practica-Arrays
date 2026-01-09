public class RotacionAlaIzquierda {
    public static void main (String[] args){

        int numeros [] = new int[10];

        for (int i = 0; i < numeros.length; i++){
            numeros[i] = (int)(Math.random()*101);
            System.out.print(numeros[i]+" ");
        }
        int aux = numeros[0];
        for (int i=0; i<numeros.length-1; i++){
             numeros[i] = numeros[i+1];
        }
        numeros[numeros.length-1] = aux;
        System.out.println();

        for (int i = 0; i < numeros.length; i++){
            System.out.print(numeros[i]+" ");
        }
    }
}
