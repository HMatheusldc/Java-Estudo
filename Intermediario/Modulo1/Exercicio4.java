import java.util.Locale;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Valor do Dolar: ");
        double dolar = sc.nextDouble();
        
        System.out.println("Quantos Você quer converter? ");
        double real = sc.nextDouble();

        double resultado = CurrencyConverter.Convertor(dolar, real);
        
        System.out.printf("%.2f%n", resultado);

        sc.close();
    }
}