package Modulo2;
    import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args){
        exercicio();
    }
    public static void exercicio(){
        Scanner scanner = new Scanner(System.in);
        int hora_inicial = scanner.nextInt();
        int hora_final = scanner.nextInt();

        int duracao;
        if (hora_inicial < hora_final) {
            duracao = hora_final - hora_inicial;
        }
        else {
            duracao = 24 - hora_inicial + hora_final;
        }

        System.out.println("Duração do jogo: " + duracao + " horas");

        scanner.close();
    }
}
