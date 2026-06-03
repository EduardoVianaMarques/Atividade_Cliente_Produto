package com.example.evm.service;

import com.example.evm.model.Produto;
import com.example.evm.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public Produto save(Produto produto){
        return repository.save(produto);
    }

    public List<Produto> findAll(){
        return repository.findAll();
    }

    public Optional<Produto> findById(Long id) {
        return repository.findById(id);
    }

    public Produto update(Long id, Produto produto) {
        Produto produtoExistente = repository.findById(id).get();
        produtoExistente.setNome(produto.getNome());
        produtoExistente.setPreco(produto.getPreco());
        return repository.save(produtoExistente);
    }

    public void delete(Long id) {
        repository.deleteById(id);

    }

}
