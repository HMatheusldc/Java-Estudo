class SalarioTaxa {
    String nome;
    double salario_bruto;
    double taxa;
    
    public double salario_liquido(){
        double sobra = salario_bruto - taxa;
        return sobra;
    }
    public void salario_extra(double porcentagem){
        salario_bruto += salario_bruto * (porcentagem / 100.0);
    }

}

