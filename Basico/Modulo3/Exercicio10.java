package Modulo3;
    
import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args){
        exercicio();
    }

    public static void exercicio(){

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();


        for (int i = 1; i <= n ; i++){
            
            
            long total1 = i * i;
            long total2 = i * i * i;

            System.out.println( i + " " + total1 + " " + total2 );
            }
        

        sc.close();
    }
}
        