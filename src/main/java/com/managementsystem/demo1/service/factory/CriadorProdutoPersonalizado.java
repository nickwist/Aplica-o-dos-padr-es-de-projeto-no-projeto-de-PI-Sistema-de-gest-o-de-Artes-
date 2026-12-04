package com.managementsystem.demo1.service.factory;

import com.managementsystem.demo1.model.Produto;
import com.managementsystem.demo1.model.TipoProduto;

public class CriadorProdutoPersonalizado extends CriadorProduto {

    @Override
    public Produto criarProduto() {
        Produto produto = new Produto();
        produto.setTipo(TipoProduto.PERSONALIZADO);

        return produto;
    }
}