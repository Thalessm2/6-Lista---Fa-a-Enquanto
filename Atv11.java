package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1;
        double porc;
        double mult;
        int cont =0;
        System.out.println("Escreva um valor inicial");
        n1 = sc.nextInt();
        mult = n1 * 0.05;
        porc = n1;
        do {
            porc = porc + mult;
            System.out.println(n1 + "+" + mult + "=" + porc);
            cont=(cont+1);
            System.out.println("A quantidade de repetição utilizada foi de:"+cont);
        } while (porc < 1000);
        sc.close();

    }
}
