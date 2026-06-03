package com.example.evm.controler;

import com.example.evm.model.Produto;
import com.example.evm.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produto")
public class ProdutoControler {
    private final ProdutoService service;

    public ProdutoControler(ProdutoService service) {
        this.service = service;
    }
    @PostMapping
    public Produto cadastrar(@RequestBody Produto produto){
        return service.save(produto);
    }

    @GetMapping
    public List<Produto> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Produto> findById(@PathVariable Long id){
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Produto update(@PathVariable Long id, @RequestBody Produto produto){
        return service.update(id, produto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}

