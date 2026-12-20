class CurrencyConverter {


    public static final double iof = 0.06;

    public static double Convertor(double dolar, double real){
        return  dolar * real * (1.0 + iof);
    }
    
}
