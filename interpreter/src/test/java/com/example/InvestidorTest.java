package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class InvestidorTest {
    @Test
    void testRendimentoSimples() {
        Investidor investidor = new Investidor(1000, 0.05);
        double resultado = investidor.calcularRendimento("capital * taxa");
        Assertions.assertEquals(50, resultado);
    }

    @Test
    void testRendimentoComSoma() {
        Investidor investidor = new Investidor(2000, 0.1);
        double resultado = investidor.calcularRendimento("capital + capital * taxa");
        Assertions.assertEquals(400, resultado);
    }

    @Test
    void testRendimentoComSubtracao() {
        Investidor investidor = new Investidor(1500, 0.08);
        double resultado = investidor.calcularRendimento("capital - capital * taxa");
        Assertions.assertEquals(0, resultado);
    }

    @Test
    void testRendimentoComMultiplicacao() {
        Investidor investidor = new Investidor(500, 0.2);
        double resultado = investidor.calcularRendimento("capital * taxa * 2");
        Assertions.assertEquals(200, resultado);
    }

    @Test
    void testRendimentoComDivisao() {
        Investidor investidor = new Investidor(1000, 4);
        double resultado = investidor.calcularRendimento("capital / taxa");
        Assertions.assertEquals(250, resultado);
    }
}
