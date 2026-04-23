package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, cont;
        System.out.println("Digite um numero (0 para parar)");
        do
        {
            n = sc.nextInt();
            System.out.println("O dobro desse numero é: " + n * 2);
        }while (n != 0);
        sc.close();
    }
}
