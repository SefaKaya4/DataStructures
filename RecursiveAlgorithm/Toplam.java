package RecursiveAlgorithm;


import java.util.Scanner;

public class Toplam {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("data değeri giriniz");
        int data=scanner.nextInt();
        System.out.println(toplam(data));








    }
    public static int toplam(int data){

        if (data==1){
            return 1;

        }
           return  data+toplam(data-1);


    }





}