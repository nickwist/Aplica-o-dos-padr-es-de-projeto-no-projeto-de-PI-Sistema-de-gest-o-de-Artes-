package com.managementsystem.demo1.service.factory;

import com.managementsystem.demo1.model.Produto;
import com.managementsystem.demo1.model.TipoProduto;

public class CriadorProdutoPrePronto extends CriadorProduto {

    @Override
    public Produto criarProduto() {
        Produto produto = new Produto();
        produto.setTipo(TipoProduto.PRE_PRONTO);
        produto.setQuantidadeEstoque(0);

        return produto;
    }
}