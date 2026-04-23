package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,div;
        System.out.println("Digite um numero maior que 1:");
        n= sc.nextInt();
        if (n>1) {
            div = n;
            do {
                div=div/2;
                System.out.println(n + ":" + "2" + "="+ div);
            } while (div > 1);
        }else {
            System.out.println("Invalido");
        }
        }
}
