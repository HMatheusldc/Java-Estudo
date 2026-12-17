package Modulo2;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args){
        exercicio();
    }
    public static void exercicio(){
    Locale.setDefault(Locale.US);
    Scanner scanner = new Scanner(System.in);
    double num1 = scanner.nextDouble();

    if(num1 > 0 && num1 < 25){
        System.out.println("Intervalo (0.25)");
    }
    else if(num1 >= 25 && num1 < 50){
        System.out.println("Intervalo (25.50)");
    }
    else if(num1 >= 50 && num1 < 75){
        System.out.println("Intervalo (50.75)");
    }
    else if(num1 >= 75 && num1 <= 100){
        System.out.println("Intervalo (75.100)");
    }
    else{
        System.out.println("Fora do intervalo");
    }


    scanner.close();
}
}

