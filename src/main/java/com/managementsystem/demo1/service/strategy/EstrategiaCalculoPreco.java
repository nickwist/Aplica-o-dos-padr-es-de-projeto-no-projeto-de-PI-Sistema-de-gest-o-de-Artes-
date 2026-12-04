package com.managementsystem.demo1.service.strategy;

import java.math.BigDecimal;

public interface EstrategiaCalculoPreco {
    BigDecimal calcular(BigDecimal valorManual, BigDecimal custoMateriais);
}