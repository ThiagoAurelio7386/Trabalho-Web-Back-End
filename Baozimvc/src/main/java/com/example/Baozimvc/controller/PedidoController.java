package com.example.Baozimvc.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Baozimvc.model.Cliente;
import com.example.Baozimvc.model.Pedido;
import com.example.Baozimvc.model.Produto;
import com.example.Baozimvc.repository.ClienteRepository;
import com.example.Baozimvc.repository.PedidoRepository;
import com.example.Baozimvc.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final ProdutoRepository produtoRepo;

    public PedidoController(PedidoRepository pedidoRepo, ClienteRepository clienteRepo, ProdutoRepository produtoRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
        this.produtoRepo = produtoRepo;
    }

    @PostMapping
    public Pedido registrar(@RequestParam Long clienteId,
                            @RequestParam Long produtoId,
                            @RequestParam int quantidade) {
        Cliente cliente = clienteRepo.findById(clienteId).orElseThrow();
        Produto produto = produtoRepo.findById(produtoId).orElseThrow();

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(quantidade);

        return pedidoRepo.save(pedido);
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepo.findAll();
    }
    
    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return pedidoRepo.findById(id).orElseThrow();
    }
    
}
