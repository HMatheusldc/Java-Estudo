package Modulo3;

    import java.util.Scanner;

public class Exercicio4{
    public static void main(String[] args){
    exercicio();
}


public static void exercicio(){

    Scanner sc = new Scanner(System.in);
    int valor = sc.nextInt();

    for (int i = 1 ; i <= valor  ; i++){
        i += 1;
        if (i % 2 == 0)
        {
            System.out.println(i);
        }
    }
    sc.close();

}
}