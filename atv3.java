package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, soma;
        System.out.println("Digite um numero (0 para parar)");
        soma=0;
        do
        {
            n = sc.nextInt();
            if (n % 3 == 0)
            {
                soma = soma+n;
            }
        }while (n != 0);
        System.out.println("A  soma dos numeros multiplos de 3: " +soma);
        sc.close();
    }
}
