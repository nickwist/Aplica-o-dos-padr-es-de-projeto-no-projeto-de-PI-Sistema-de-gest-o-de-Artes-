package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public interface EstadoEncomenda {

    SituacaoEncomenda getSituacao();

    boolean podeIrPara(SituacaoEncomenda proximaSituacao);
}