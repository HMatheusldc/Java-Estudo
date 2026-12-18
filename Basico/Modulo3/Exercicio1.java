package Modulo3;

    import java.util.Locale;
    import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args){
        exercicio();
    }
    public static void exercicio(){
        Scanner Scanner = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int senha = Scanner.nextInt();
        while(senha !=2002){
            System.out.println("Senha Invalida");

            senha = Scanner.nextInt();
            break;
        }
        System.out.println("Acesso Permitido");

        Scanner.close();
    }
}
