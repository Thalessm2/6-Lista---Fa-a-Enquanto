package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, cont;
        System.out.println("Digite um numero (0 para parar)");
        cont = -1;
        do
        {
            n = sc.nextInt();
            if (n % 5 == 0)
            {
                cont = cont + 1;
            }
        }while (n != 0);
        System.out.println("Tem " + cont + " numeros multiplos de 5");
        sc.close();
    }
}
