package com.aula.spring_security.services;

import com.aula.spring_security.models.ProdutoModel;
import com.aula.spring_security.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public List<ProdutoModel> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Optional<ProdutoModel> buscarProduto(Long id) {
        return produtoRepository.findById(id);
    }

    public ProdutoModel criarProdutos(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public void deletarProduto(Long id) {
        produtoRepository.deleteById(id);
    }

    public ProdutoModel atualizarProduto(ProdutoModel produtoModel, Long id) {
        produtoModel.setId(id);
        return produtoRepository.save(produtoModel);
    }


}
