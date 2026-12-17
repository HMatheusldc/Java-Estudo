package Modulo2;
    
import java.util.Locale;
import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args){
        exercicio();
    }
    public static void exercicio(){
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);
        Double num1 = scanner.nextDouble();

        if(num1 > 0 && num1 <= 2000 ){
            System.out.println("Isento");
        }
        else if (num1 > 2000 && num1 <= 3000){
            double imposto = (num1 - 2000) * 0.08;
            System.out.println(imposto);

        }
        else if (num1 > 3000 && num1 <= 4500){
            double imposto = (num1 - 3000) * 0.18 + 1000 * 0.08;
            System.out.println(imposto);

        }
        else{
            double imposto = (num1 - 4500) * 0.28 + 1500 * 0.18 + 1000 * 0.08;
            System.out.println(imposto);

        }

        scanner.close();
    }
}
