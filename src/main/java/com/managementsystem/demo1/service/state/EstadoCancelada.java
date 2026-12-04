package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public class EstadoCancelada implements EstadoEncomenda {

    @Override
    public SituacaoEncomenda getSituacao() {
        return SituacaoEncomenda.CANCELADA;
    }

    @Override
    public boolean podeIrPara(SituacaoEncomenda proximaSituacao) {
        return false;
    }
}