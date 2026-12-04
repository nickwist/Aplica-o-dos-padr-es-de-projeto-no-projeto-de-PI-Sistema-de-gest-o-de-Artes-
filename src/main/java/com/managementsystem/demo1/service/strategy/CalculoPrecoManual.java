package com.managementsystem.demo1.service.strategy;

import java.math.BigDecimal;

public class CalculoPrecoManual implements EstrategiaCalculoPreco {

    @Override
    public BigDecimal calcular(BigDecimal valorManual, BigDecimal custoMateriais) {
        if (valorManual == null || valorManual.signum() <= 0) {
            throw new IllegalArgumentException("Informe um valor de venda válido.");
        }

        return valorManual;
    }
}