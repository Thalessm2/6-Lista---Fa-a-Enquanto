package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int cont = 0;
        do {
            System.out.println("Digite um numero(0 para acabar)");
            num = sc.nextInt();
            if ((num > 10) && (num < 50)) {
                cont = (cont + 1);
            }
        }
            while (num != 0) ;
            {
            }
            System.out.println("A quantidade de numeros maiores que 10 e menores que 50 sao de " + cont);
sc.close();
    }
}