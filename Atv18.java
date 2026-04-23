package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class    Atv18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int cont = 0;
        int maiores = 0;
        int menores = 0;
        do {
            System.out.println("Escreva um numero");
            num = sc.nextInt();
            if (num > 50) {
                maiores = (maiores + 1);
            } else if (num < 20) {
                menores = (menores + 1);

            }
            cont = (cont + 1);
        }
        while (cont < 10);
        System.out.println("A quantidade de numeros maiores que 50 e de:" + maiores);
        System.out.println("A quantidade de numeros menores que 20 e de:" + menores);
        sc.close();
    }


}

