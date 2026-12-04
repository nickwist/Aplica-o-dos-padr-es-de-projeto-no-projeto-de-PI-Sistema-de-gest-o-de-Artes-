package com.managementsystem.demo1.service.observer;

import com.managementsystem.demo1.model.MovimentacaoMaterial;

public interface ObservadorEstoque {

    void atualizar(MovimentacaoMaterial movimentacao);
}