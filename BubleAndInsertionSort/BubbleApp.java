package BubleAndInsertionSort;


public class BubbleApp {
    public static void main(String[] args){
        Bubble dizi = new Bubble(10);
        dizi.insert(77);
        dizi.insert(66);
        dizi.insert(22);
        dizi.insert(55);
        dizi.insert(11);
        dizi.insert(44);
        dizi.insert(88);
        dizi.insert(99);
        dizi.insert(33);
        dizi.insert(21);

        //dizinin siralanmamis hali

        dizi.bubbleSort();

        System.out.println("Dizi Siralandiktan Sonra: ");
        dizi.display();

    }
}

