
package com.example.baozistore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.baozistore.model.Cliente;
import com.example.baozistore.model.Pedido;
import com.example.baozistore.model.Produto;
import com.example.baozistore.repository.ClienteRepository;
import com.example.baozistore.repository.PedidoRepository;
import com.example.baozistore.repository.ProdutoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido salvar(Pedido pedido) {

        Long clienteId = pedido.getCliente().getId();
        Long produtoId = pedido.getProduto().getId();

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() ->
                    new RuntimeException("Cliente não encontrado"));

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() ->
                    new RuntimeException("Produto não encontrado"));

        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Pedido não encontrado"));
    }

    public Pedido atualizar(Long id, Pedido dados) {

        Pedido pedido = buscarPorId(id);

        Long clienteId = dados.getCliente().getId();
        Long produtoId = dados.getProduto().getId();

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() ->
                    new RuntimeException("Cliente não encontrado"));

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() ->
                    new RuntimeException("Produto não encontrado"));

        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(dados.getQuantidade());

        return pedidoRepository.save(pedido);
    }

    public void deletar(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }
}

