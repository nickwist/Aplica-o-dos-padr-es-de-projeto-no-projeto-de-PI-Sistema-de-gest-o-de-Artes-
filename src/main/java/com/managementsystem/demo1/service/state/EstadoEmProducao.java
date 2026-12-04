package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public class EstadoEmProducao implements EstadoEncomenda {

    @Override
    public SituacaoEncomenda getSituacao() {
        return SituacaoEncomenda.EM_PRODUCAO;
    }

    @Override
    public boolean podeIrPara(SituacaoEncomenda proximaSituacao) {
        return proximaSituacao == SituacaoEncomenda.PRONTA
                || proximaSituacao == SituacaoEncomenda.CANCELADA;
    }
}