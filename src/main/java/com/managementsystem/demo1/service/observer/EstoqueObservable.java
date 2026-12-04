package com.managementsystem.demo1.service.observer;

import com.managementsystem.demo1.model.MovimentacaoMaterial;

import java.util.ArrayList;
import java.util.List;

public class EstoqueObservable {

    private final List<ObservadorEstoque> observadores = new ArrayList<>();

    public void adicionarObservador(ObservadorEstoque observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void removerObservador(ObservadorEstoque observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(MovimentacaoMaterial movimentacao) {
        for (ObservadorEstoque observador : observadores) {
            observador.atualizar(movimentacao);
        }
    }
}