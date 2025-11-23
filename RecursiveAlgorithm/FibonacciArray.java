package RecursiveAlgorithm;

public class FibonacciArray {
    public static void main(String[] args) {
        int dizi[] = {1, 1, 2, 3, 5, 8, 13, 21, 24};

        System.out.println(sumToplam(dizi,0));
    }

    public static int sumToplam(int[] dizi, int indis) {

        if (indis==dizi.length) {


            return 0;

        }

        return dizi[indis] + sumToplam(dizi, indis + 1);


    }


}
