    import java.util.Locale;
    import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        SalarioTaxa pessoa = new SalarioTaxa();

        System.out.print("Seu Nome: ");
        pessoa.nome = sc.nextLine();
        System.out.print("Seu Salario Bruto: ");
        pessoa.salario_bruto = sc.nextDouble();
        System.out.print("Seu Taxa: ");
        pessoa.taxa = sc.nextDouble();

        System.out.printf("Nome: " + pessoa.nome + " Salario liquido: " + pessoa.salario_liquido());

        System.out.print(" Seu Bonus: ");
        double porcentagem = sc.nextDouble();
        pessoa.salario_extra(porcentagem);
        
        System.out.printf("Nome: " + pessoa.nome + " Seu Salario Com Extra: " + pessoa.salario_liquido());

        sc.close();
    }
}
