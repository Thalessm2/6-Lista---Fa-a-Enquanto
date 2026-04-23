package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,maior,menor;
        System.out.println("Digite um numero (0 para parar)");
        n = sc.nextInt();
        maior = n;
        menor = n;
        if (n !=0)
        {
            do {

                if (n > maior) {
                    maior = n;
                } else if (n < menor) {
                    menor = n;
                }
                n = sc.nextInt();
            } while (n != 0);
            System.out.println("O maior numero: "+maior);
            System.out.println("O menor numero: "+menor);
        }
        }
}
