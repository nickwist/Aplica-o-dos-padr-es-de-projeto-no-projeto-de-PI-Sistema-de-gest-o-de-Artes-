package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public class EstadoEntregue implements EstadoEncomenda {

    @Override
    public SituacaoEncomenda getSituacao() {
        return SituacaoEncomenda.ENTREGUE;
    }

    @Override
    public boolean podeIrPara(SituacaoEncomenda proximaSituacao) {
        return false;
    }
}       