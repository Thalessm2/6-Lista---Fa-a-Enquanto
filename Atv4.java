package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1 = 0;
        double cont;
        double soma = n1;
        double cont1 = 0;
        do {
            System.out.println("Digite um numero");
            n1 = sc.nextDouble();
            if (n1 > 0) {
                soma = (n1 + soma);
                cont1 = (cont1 + 1);
            }

        } while (n1 >= 0);
        cont = (soma / cont1);
        System.out.println("A media dos seus numeros e de:" + cont);
        sc.close();
    }
}
