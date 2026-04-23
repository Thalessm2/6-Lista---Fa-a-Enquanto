package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor = 0;
        double cont;
        double soma = valor;
        double descont;
        double fin;
        do {
            System.out.println("digite um valor,digite 0 para parar");
            valor = sc.nextInt();
            soma = soma + valor;

        } while (valor != 0);
        System.out.println("O total da compra foi de:"+soma+"R$");
        if (soma > 500) {
            descont = (soma * 0.10);
            fin = (soma - descont);
            System.out.println("O valor final dos produtos com o desconto e de:"+fin+"R$");
            sc.close();
        }
    }
}
