package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, cont;
        System.out.println("Digite um numero (0 para parar)");
        cont = 0;
        do
        {
            n = sc.nextInt();
            if (n>20 && n<80)
            {
                cont = cont + 1;
            }
        }while (n != 0);
        System.out.println("Numeros dentro do intervalo: "+cont);
        sc.close();
    }
}
