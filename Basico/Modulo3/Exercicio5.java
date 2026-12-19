package Modulo3;
    import java.util.Scanner;
public class Exercicio5 {
    public static void main(String[] args){
        exercicio();
    }
    public static void exercicio(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantos valores vc deseja digitar? ");
        int X = sc.nextInt();
        int out = 0;
        int in = 0;

        for (int i = 0; X > i; i++){
            
            double y = sc.nextDouble();
            
            if(y >= 10 && y <= 20){
                in +=1;}
            else{
                out +=1;
            }
        }
        System.out.println("Total de: " + in + " in");
        System.out.println("total de: " + out + " out");
        sc.close();
    }
}
