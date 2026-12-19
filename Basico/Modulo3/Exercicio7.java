package Modulo3;
    import java.util.Locale;
    import java.util.Scanner;
public class Exercicio7 {
    public static void main(String[] args){
    exercicio();
}

public static void exercicio(){

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner (System.in);

    int n = sc.nextInt();

    for(int i = 0; n > i; i++){
        
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();

        if(n2 != 0){
            double total = n1/n2;
            System.out.printf("%.1f%n",total);
        }
        else{
            System.out.println("divisao impossivel");
        }


    }
    sc.close();
}
}