package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, soma, cont;
        soma = 0;
        cont = 0;
        System.out.println("escreva 8 numeros");
        do {
            n = sc.nextInt();
            if (n > 50) {
                soma = soma + n;
            }
            cont = cont + 1;
        } while (cont < 8);

        System.out.println("a soma de todos os numero maior que 50 e de:" + soma);
        sc.close();
    }
}
