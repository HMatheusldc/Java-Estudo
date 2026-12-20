    import java.util.Locale;
    import java.util.Scanner;
    
public class Exercicio1 {

    public static void main(String[] args) {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);


    TrianguloEX1 medida = new TrianguloEX1();


        medida.a = sc.nextDouble();
        medida.b = sc.nextDouble();

        double area = medida.area();
        double perimetro = medida.perimetro();
        double diagonal = medida.diagonal();

        System.out.printf("%.2f%n",area);
        System.out.printf("%.2f%n",perimetro);
        System.out.printf("%.2f%n", diagonal);

    sc.close();
    }
}
