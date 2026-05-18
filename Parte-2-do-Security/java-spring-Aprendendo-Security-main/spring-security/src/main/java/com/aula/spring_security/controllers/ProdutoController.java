package com.aula.spring_security.controllers;

import com.aula.spring_security.models.ProdutoModel;
import com.aula.spring_security.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<ProdutoModel> listarProdutos() {
        return produtoService.listarProdutos();
    }

    @GetMapping("/{id}")
    public Optional<ProdutoModel> buscarProduto(@PathVariable Long id) {
        return produtoService.buscarProduto(id);
    }

    @PostMapping
    public ProdutoModel criarProdutos(@RequestBody ProdutoModel produtoModel) {
        return produtoService.criarProdutos(produtoModel);
    }

    @DeleteMapping("/{id}")
    public void deletarProduto(@PathVariable Long id) {
        produtoService.deletarProduto(id);
    }

    @PutMapping("/{id}")
    public ProdutoModel atualizarProduto(@RequestBody ProdutoModel produtoModel, @PathVariable Long id) {
        return produtoService.atualizarProduto(produtoModel, id);
    }

}
