package Modulo3;

    import java.util.Scanner;
    import java.util.Locale;

public class Exercicio2 {
    public static void main(String[] args){
        exercicio();
    }
    public static void exercicio(){
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        while (x != 0 && y != 0){

            if (x > 0 && y > 0){
                System.out.println("Q1");}

            else if (x < 0 && y > 0){
                System.out.println("Q2");}

            else if (x < 0 && y < 0){
                System.out.println("Q3");}

            else{
                System.out.println("Q4");}

            x = scanner.nextInt();
            y = scanner.nextInt();
            }

        scanner.close();
    }
}
