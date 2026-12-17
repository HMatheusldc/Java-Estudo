package Modulo2;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args){
        exercicio();

    } 

    public static void exercicio(){
        System.out.println("Digite o código do produto e a quantidade desejada:");
        System.out.println("1 - Cachorro Quente - R$ 4,00");
        System.out.println("2 - X-Salada - R$ 4,50");
        System.out.println("3 - X-Bacon - R$ 5,00");
        System.out.println("4 - Torrada - R$ 2,00");
        System.out.println("5 - Refri - R$ 1,50");

        Scanner scanner = new Scanner(System.in);
        int escolha = scanner.nextInt();
        int quantidade = scanner.nextInt();
        double total;


        if (escolha == 1) {
            total = 4 * quantidade;
            System.out.println("Total: R$: " + total);
        }
        
        else if (escolha == 2) {
            total = 4.5 * quantidade;
            System.out.println("Total: R$: " + (total));
        }
        
        else if (escolha == 3) {
            total = 5 * quantidade;
            System.out.println("Total: R$: " + ( total));        }
        
        else if (escolha == 4) {
            total = 2 * quantidade;
            System.out.println("Total: R$: " + total);        }
        
        else {
            total = 1.5 * quantidade;
            System.out.println("Total: R$: " + total);        }

    scanner.close();
    }
    
}