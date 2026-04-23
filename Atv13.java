package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = 0;
        int cont = 0;
        int soma = n1;
        int media;
        do {
            System.out.println("Escreva um numero");
            n1 = sc.nextInt();
            cont = (cont + 1);
            soma = (soma + n1);
            media = soma / cont;
        }
        while (n1 != 0);
        System.out.println("A quantidade de numeros digitados foi " + cont);
        System.out.println("A soma de todos os numeros foi de " + soma);
        System.out.println("A media foi de " + media);
        sc.close();


    }
}
