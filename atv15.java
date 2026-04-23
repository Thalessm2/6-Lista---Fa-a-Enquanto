package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senha;
        System.out.println("Digite uma senha de 4 digitos:");
        do
        {
            senha = sc.nextInt();
            if (senha!=1234) {
                System.out.println("Senha incorreta,tente novamente");
            }
        }while (senha != 1234);
        System.out.println("Senha correta.");
        sc.close();
    }
}
