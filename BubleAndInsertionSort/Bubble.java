package BubleAndInsertionSort;

public class Bubble {
    long temp;
    private long[] dizi;
    private int elemanSayisi;

    public Bubble(int max){
        dizi = new long[max];
        elemanSayisi = 0;
    }
    public void insert(long value){
        dizi[elemanSayisi] = value;
        elemanSayisi++;
    }
    public void display(){
        for(int i=0; i<elemanSayisi; i++) {
            System.out.print(dizi[i] + " ");
        }
        System.out.println();
    }
    public void swap(int a, int b){
        temp = dizi[a];
        dizi[a] = dizi[b];
        dizi[b] = temp;
    }
    public void bubbleSort(){
        for (int i = 0; i<elemanSayisi-1; i++) {//BU SAĞA ATMA İŞLEMİ KAÇ DEFA TEKRAR EDECEK ONU BELİRLEMİŞ OLUYORUZ.
            for (int j = 0; j<elemanSayisi-i-1; j++) { //EN BÜYÜK ELEMANI BİR SAĞA ATIYORUZ.
                ///burda eleman-1 olması  Dizinin son elemanı (örneğin 5. eleman) için dizi[j+1]'i kontrol edemeyiz, çünkü bu dizi[6] demektir ve dizi sınırlarını aşar


                if (dizi[j] > dizi[j+1])
                    swap(j,j+1);
            }
        }
    }

}

