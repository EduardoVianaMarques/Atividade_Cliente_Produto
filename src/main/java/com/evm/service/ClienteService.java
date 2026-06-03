package com.example.evm.service;

import com.example.evm.model.Cliente;
import com.example.evm.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente save(Cliente cliente){
        return repository.save(cliente);
    }

    public List<Cliente> findAll(){
        return repository.findAll();
    }

    public Optional<Cliente> findById(Long id) {
        return repository.findById(id);
    }

    public Cliente update(Long id, Cliente cliente) {
        Cliente request = repository.findById(id).get();
        cliente.setNome(request.getNome());

        return repository.save(request);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
