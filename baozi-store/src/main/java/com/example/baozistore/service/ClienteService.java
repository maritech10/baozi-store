package com.example.baozistore.service;

import com.example.baozistore.model.Cliente;
import com.example.baozistore.repository.ClienteRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente salvar(Cliente cliente) {
        return repository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Cliente não encontrado"));
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
