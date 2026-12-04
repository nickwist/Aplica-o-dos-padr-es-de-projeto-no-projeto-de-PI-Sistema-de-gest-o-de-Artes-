package com.managementsystem.demo1.service.observer;

import com.managementsystem.demo1.model.MovimentacaoMaterial;
import org.springframework.stereotype.Component;

@Component
public class NotificadorEstoque implements ObservadorEstoque {

    @Override
    public void atualizar(MovimentacaoMaterial movimentacao) {

        System.out.println("===== NOTIFICAÇÃO DE ESTOQUE =====");

        System.out.println(
                "Material: " + movimentacao.getMaterial().getNome()
        );

        System.out.println(
                "Tipo de movimentação: " + movimentacao.getTipo()
        );

        System.out.println(
                "Quantidade: " + movimentacao.getQuantidade()
        );

        System.out.println(
                "Saldo anterior: " + movimentacao.getSaldoAnterior()
        );

        System.out.println(
                "Saldo atual: " + movimentacao.getSaldoAtual()
        );

        System.out.println("=================================");
    }
}