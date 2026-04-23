package atividades.WHILELISTA6;

import java.util.Scanner;

public class atv10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,par,impar;
        System.out.println("Digite um numero (0 para parar)");
        n = sc.nextInt();
        par = 0;
        impar = 0;
        if (n !=0)
        {
            do {

                if (n%2==0) {
                    par =par+ n;
                } else {
                    impar=impar+ n;
                }
                n = sc.nextInt();
            } while (n != 0);
            System.out.println("A soma dos pares é: "+par);
            System.out.println("A soma dos impares é: "+impar);
    }
}}

