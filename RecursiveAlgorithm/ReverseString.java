package RecursiveAlgorithm;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Metin Giriniz:");
        String metin = input.nextLine();
        System.out.println(reverseOf(metin));
    }

    public static String reverseOf(String metin) {
        System.out.println("girdi:"+   metin);
        if (metin.length() == 0) {

            return metin;
        } else {

            int n = metin.length();
            String result=metin.charAt(n - 1) + reverseOf(metin.substring(0, n - 1));
            System.out.println("çıktı:"  +result);

            return result;

        }

    }
}