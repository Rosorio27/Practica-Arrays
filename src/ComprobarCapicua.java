public class ComprobarCapicua {
    public static void main(String[] args) {

        int num[] = new int[]{1, 2, 3, 2, 1};
        boolean sies = true;

        for (int i=0; i<num.length/2; i++){
            if (num[i] != num[num.length-i-1]){
                sies = false;
                break;
            }
        }

        if(sies){
            System.out.println("Este numero si es capicua");
        }else {
            System.out.println("Este numero si no es capicua");
        }
    }
}
