package Modulo1;
public class Modulo1 {
    public static void main(String[] args){
    exercicio1();
    exercicio2();
    exercicio3();
    exercicio4();
    exercicio5();
    }
        public static void exercicio1 () {
        int a = 10;
        int s = 20;
        int d = a + s;
        System.out.println(d);
        
        int z = -30;
        int x = 10;
        int c = z + x;
        System.out.println(c);

        int q = 0;
        int w = 0;
        int e = q + w;
        System.out.println(e);
        System.out.println();
        }
        public static void exercicio2 (){
        double pi = 3.14159;

        double raio = pi*Math.pow(2, 2);
            double raio2 = pi*Math.pow(100.64, 2);
            double raio3 = pi*Math.pow(150.00, 2);

            System.out.println(raio);
            System.out.println(raio2);
            System.out.println(raio3);
            System.out.println();
        }
        public static void exercicio3 (){
        int a = 5;
        int s = 6;
        int d = 7;
        int f = 8;
        int total1 = a * s - d * f;
        System.out.println(total1);
        
        int z = 5;
        int x = 6;
        int c = -7;
        int v = 8;
        int total2 = z * x - c * v;
        System.out.println(total2);
        System.out.println();
        }
        public static void exercicio4 (){
        int q = 25;
        int w = 100;
        double e = 5.50;
        double total1= w * e;
        System.out.println("Numero:" +q);
        System.out.println("Salario:" + total1);
        
        int a = 1;
        int s = 200;
        double d = 20.50;
        double total2= s * d;
        System.out.println("Numero:" + a);
        System.out.println("Salario:" + total2);
        
        int z = 6;
        int x = 145;
        double c = 15.55;
        double total3= x * c;
        System.out.println("Numero:" + z);
        System.out.println("Salario:" + total3);
        System.out.println();

        }
        public static void exercicio5() {

        int qtd1 = 1;
        double valor1 = 5.30;
        int qtd2 = 2;
        double valor2 = 5.10;
        double total1 = (qtd1 * valor1) + (qtd2 * valor2);
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total1);

        int qtd3 = 2;
        double valor3 = 15.30;

        int qtd4 = 4;
        double valor4 = 5.20;
        double total2 = (qtd3 * valor3) + (qtd4 * valor4);
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total2);

        int qtd5 = 1;
        double valor5 = 15.10;
        int qtd6 = 1;
        double valor6 = 15.10;
        double total3 = (qtd5 * valor5) + (qtd6 * valor6);
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", total3);
        System.out.println();
    }
}

