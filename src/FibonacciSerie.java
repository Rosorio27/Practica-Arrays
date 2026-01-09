public class FibonacciSerie {
    public static void main(String[] args) {

        int num[] = new int[10];
        int result=0;

        num[0]=0;
        num[1]=1;

        int actual0;
        int anterior;


        for (int i=2;i<num.length;i++){

           anterior=num[i-2];
           actual0=num[i-1];
           result= anterior+actual0;
           num[i]=result;

            System.out.println(result);
        }

    }
}
