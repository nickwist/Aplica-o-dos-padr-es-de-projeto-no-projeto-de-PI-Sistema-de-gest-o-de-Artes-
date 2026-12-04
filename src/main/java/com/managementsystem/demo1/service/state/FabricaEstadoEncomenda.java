package com.managementsystem.demo1.service.state;

import com.managementsystem.demo1.model.SituacaoEncomenda;

public class FabricaEstadoEncomenda {

    public static EstadoEncomenda criar(SituacaoEncomenda situacao) {

        if (situacao == null) {
            throw new IllegalArgumentException(
                    "A situação da encomenda não pode ser nula."
            );
        }

        return switch (situacao) {
            case PENDENTE -> new EstadoPendente();
            case EM_PRODUCAO -> new EstadoEmProducao();
            case PRONTA -> new EstadoPronta();
            case ENTREGUE -> new EstadoEntregue();
            case CANCELADA -> new EstadoCancelada();
        };
    }
}