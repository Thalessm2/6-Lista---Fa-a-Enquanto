package Lista6_Faça_Enquanto;

import java.util.Scanner;

public class Atv14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;
        do {
            System.out.println("Digite uma nota ");
            nota = sc.nextInt();
        }
        while (nota < 0 || nota > 10);
        System.out.println("A nota certa e "+nota);
        sc.close();


    }
}
