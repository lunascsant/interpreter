package com.example;

public class Investidor {
    private double capital;
    private double taxa;

    public Investidor(double capital, double taxa) {
        this.capital = capital;
        this.taxa = taxa;
    }

    public double getCapital() {
        return capital;
    }

    public void setCapital(double capital) {
        this.capital = capital;
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }

    public double calcularRendimento(String formula) {
        return CalculadoraFinanceira.calcularRendimento(capital, taxa, formula);
    }
}
