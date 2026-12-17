package Modulo2;

import java.util.Scanner;
import java.util.Locale;

public class Exercicio6 {
    public static void main(String[] args){
        exercicio();
    }
public static void exercicio(){
    Locale.setDefault(Locale.US);
    Scanner scanner = new Scanner(System.in);
    double x = scanner.nextDouble();
    double y = scanner.nextDouble();

if(x == 0 && y == 0){
        System.out.println("Origem");
    }
    else if (x > 0 && y > 0){
    System.out.println("Q1");
}
    else if (x < 0 && y > 0){
    System.out.println("Q2");
}
    else if (x < 0 && y < 0){
    System.out.println("Q3");
}
    else{
        System.out.println("Q4");
    }
    scanner.close();
}
}
