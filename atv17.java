package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,soma;
        System.out.println("Digite um numero ,0 para parar:");
        soma=0;

            do
            {
                n= sc.nextInt();
                if (n%2==0)
                {
                    soma=soma+n;
                }
                System.out.println("digite novamente");
            } while (n!=0);
        System.out.println("Soma dos pares: " +soma);

    }
}
