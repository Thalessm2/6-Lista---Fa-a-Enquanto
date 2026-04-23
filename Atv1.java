package Lista6_Faça_Enquanto;

import java.util.Scanner;
import java.util.SortedMap;

public class Atv1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1;
        int n2 = 0;
        int soma = n2;
        System.out.println("Escreva um numero limite");
        n1 = sc.nextInt();
        do {
            System.out.println("Escreva um numero");
            n2 = sc.nextInt();
            soma = (n2 + soma);
        }
        while (soma < n1);
        {
        }
        System.out.println("A soma total dos numeros foi de:"+n1);
        sc.close();
    }

}

