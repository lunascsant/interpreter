package com.example;

public class CalculadoraFinanceira {
    public static double calcularRendimento(double capital, double taxa, String formula) {
        String exp = formula.replace("capital", Double.toString(capital));
        exp = exp.replace("taxa", Double.toString(taxa));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(exp);
        return interpretador.interpretar();
    }
}
