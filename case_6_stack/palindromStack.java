package case_6_stack;

import java.util.Scanner;
import java.util.Stack;

public class palindromStack {
    public static void main(String[] args){

        Scanner put = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        System.out.print("masukan kata atau kalimat: ");
        String teks = put.nextLine();

        //memasukan setiap karater
        for (int i =0; i< teks.length(); i++){
            stack.push(teks.charAt(i));
        }

        //mengambil karakter dari stack
        String hasilBalik = "";

        while (!stack.isEmpty()) {
            hasilBalik += stack.pop();
        }

        //membandingkan teks asli dan hasil pembalikan
        String teksAsli = teks.replace(" ","");

        String teksBalik = hasilBalik.replace(" ","");

        if (teksAsli.equalsIgnoreCase(teksBalik)) {
            System.out.println("kata asli       : " + teks);
            System.out.println("kata dibalik    : " + hasilBalik);
            System.out.println("status          : palindrom " );
        } else {
            System.out.println("kata asli       :" + teks);
            System.out.println("kata dibalik    :" + hasilBalik);
            System.out.println("status          : bukan paindrom" );
        }
    }
    
}
