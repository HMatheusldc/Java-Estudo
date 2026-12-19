package Modulo3;
    import java.util.Scanner;
    import java.util.Locale;
public class Exercicio6 {
    public static void main(String[] args){
        exercicio();
    }   
    public static void exercicio(){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 0; i < N; i++){

            double valor1 = sc.nextDouble();
            double valor2 = sc.nextDouble();
            double valor3 = sc.nextDouble();
            double total = (valor1 * 2 + valor2 * 3 + valor3 * 5) / 10;

            System.out.printf("%.1f%n" , total);


        }
        sc.close();
    }
}
