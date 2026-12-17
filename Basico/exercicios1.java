public class exercicios1 {
    public static void main(String[] args){
    exercicio1();
    exercicio2();
    exercicio3();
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
        }

        public static void exercicio2 (){
        double pi = 3.14159;

        double raio = pi*Math.pow(2, 2);
            double raio2 = pi*Math.pow(100.64, 2);
            double raio3 = pi*Math.pow(150.00, 2);

            System.out.println(raio);
            System.out.println(raio2);
            System.out.println(raio3);
        }
        public static void exercicio3(){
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
        }






}
