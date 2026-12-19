package Modulo3;
    
import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args){
        exercicio();
    }

    public static void exercicio(){

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        double fatorial = 1; 

        for(int i = 1; n >= i; i++){
        
            fatorial *= i;
        }

    System.out.println(fatorial);
        sc.close();
    }
}


