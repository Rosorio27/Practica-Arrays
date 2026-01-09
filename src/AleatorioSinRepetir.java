public class AleatorioSinRepetir {
    public static void main(String[] args) {

        int num[][] = new int[5][5];
        boolean repatido = true;
        int numero =0;

        for (int i=0; i<num.length; i++){
            for (int j=0; j<num.length; j++){

                do{
                    numero = (int) (Math.random() * 101);
                    repatido = false;


                    for(int k=0; k<3; k++){
                        for(int o=0; o<3; o++){

                            if (num[k][o] == numero) {
                                repatido = true;
                                break;
                            }
                        }
                    }
                }while(repatido);

                num[i][j] = numero;

            }
        }

        for(int j=0; j<5; j++){
            for(int k=0; k<5; k++){
               System.out.println(" "+num[k][j] );
            }
        }


    }
}
