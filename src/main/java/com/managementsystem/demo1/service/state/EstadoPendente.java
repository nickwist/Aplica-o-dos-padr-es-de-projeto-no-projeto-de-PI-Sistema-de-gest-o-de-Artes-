package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public class EstadoPendente implements EstadoEncomenda {

    @Override
    public SituacaoEncomenda getSituacao() {
        return SituacaoEncomenda.PENDENTE;
    }

    @Override
    public boolean podeIrPara(SituacaoEncomenda proximaSituacao) {
        return proximaSituacao == SituacaoEncomenda.EM_PRODUCAO
                || proximaSituacao == SituacaoEncomenda.CANCELADA;
    }
}