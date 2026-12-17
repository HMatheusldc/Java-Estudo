package Modulo2;

import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {
        exercicio1();
    }

    public static void exercicio1() {
        Scanner scanner = new Scanner(System.in);

        int esc1 = scanner.nextInt();
        if (esc1 < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Positivo");
        }
        
        scanner.close();
    }
}