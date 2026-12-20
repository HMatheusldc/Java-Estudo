import java.util.Locale;
import java.util.Scanner;

public class Exercicio3{
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        Notas Aluno = new Notas();

        Aluno.nome = sc.nextLine();
        Aluno.nota1 = sc.nextDouble();
        Aluno.nota2 = sc.nextDouble();
        Aluno.nota3 = sc.nextDouble();
        
        System.out.println("  ");


        if (Aluno.calculo_nota() >= 60){
            System.out.println(Aluno.nome);
            System.out.print("Você passou, Parabens, sua nota foi: ");
            System.out.println(Aluno.calculo_nota());}
        
        else{
            double faltou = Aluno.calculo_nota() - 60;
            System.out.println(Aluno.nome);
            System.out.print("Você não Passou, sua nota foi: ");
            System.out.println(Aluno.calculo_nota());
            System.out.printf("Faltaram %.2f pontos%n", faltou);}  

        sc.close();
    }
}