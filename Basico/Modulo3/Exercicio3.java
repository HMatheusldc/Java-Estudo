package Modulo3;

    import java.util.Scanner;
    import java.util.Locale;

public class Exercicio3 {
    public static void main(String[] args){
    exercicio();
    }

    public static void exercicio(){

    Scanner scanner = new Scanner(System.in);
    Locale.setDefault(Locale.US);
        
        int numero = scanner.nextInt();
        int Álcool = 0;
        int Gasolina = 0;
        int Diesel = 0;


        while(numero != 4){

            if (numero == 1){
                Álcool += 1;}

            else if (numero == 2){
                Gasolina += 1;}

            else if (numero == 3){
                Diesel += 1;}

            numero = scanner.nextInt();
        }
        System.out.println("Álcool: " + Álcool);
        System.out.println("Gasolina: " + Gasolina);
        System.out.println("Diesel: " + Diesel);
        System.out.println("Muito Obrigado");


        scanner.close();
    }
}