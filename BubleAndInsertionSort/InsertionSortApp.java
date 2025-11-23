package BubleAndInsertionSort;

public class InsertionSortApp {
    public static void main(String[] args) {
        long[] dizi = new long[100];
        int elemanSayisi = 10;

        dizi[0] = 77;
        dizi[1] = 66;
        dizi[2] = 22;
        dizi[3] = 11;
        dizi[4] = 55;
        dizi[5] = 33;
        dizi[6] = 99;
        dizi[7] = 44;
        dizi[8] = 88;
        dizi[9] = 21;

        System.out.println("Siralanmadan Once:");
        for (int i = 0; i < elemanSayisi; i++) {
            System.out.print(dizi[i] + " ");
        }
        System.out.println();

        //Insertion Sort Algoritması
        for (int i = 1; i < elemanSayisi; i++) {
            long temp = dizi[i];
            int j = i;

            //Elemanı doğru yere yerleştirme
            while (j > 0 && dizi[j - 1] > temp) {
                dizi[j] = dizi[j - 1];
                j--;
            }

            dizi[j] = temp;
        }
    }
}