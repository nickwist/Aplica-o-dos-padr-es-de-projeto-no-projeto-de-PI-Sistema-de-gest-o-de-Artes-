package com.managementsystem.demo1.service.strategy;

import java.math.BigDecimal;

public class CalculoPrecoMateriais implements EstrategiaCalculoPreco {

    @Override
    public BigDecimal calcular(BigDecimal valorManual, BigDecimal custoMateriais) {
        if (custoMateriais == null) {
            return BigDecimal.ZERO;
        }

        return custoMateriais;
    }
}