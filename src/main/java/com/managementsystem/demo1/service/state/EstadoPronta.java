package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public class EstadoPronta implements EstadoEncomenda {

    @Override
    public SituacaoEncomenda getSituacao() {
        return SituacaoEncomenda.PRONTA;
    }

    @Override
    public boolean podeIrPara(SituacaoEncomenda proximaSituacao) {
        return proximaSituacao == SituacaoEncomenda.ENTREGUE
                || proximaSituacao == SituacaoEncomenda.CANCELADA;
    }
}