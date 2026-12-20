class TrianguloEX1 {
    public double a;
    public double b;


    public double area(){
        double area = (a * b);
       return area;}

    public double perimetro(){  
        double perimetro = 2 * (a + b) ;
       return perimetro;}

    public double diagonal(){
        double diagonal = Math.sqrt(a * a + b * b);
        return diagonal;}


}

