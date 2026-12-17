package Modulo2;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args){
        exercicio1();
    }

    public static void exercicio1(){
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int total1 = num1 % 2;

        if(total1 == 0) {
            System.out.println("par");
        }
            else{
            System.out.println("impar");
        }
        scanner.close();
    }
}