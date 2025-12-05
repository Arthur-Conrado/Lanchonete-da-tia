package com.lanchonete.api.service;

import com.lanchonete.api.dto.CriarPedidoDTO;
import com.lanchonete.api.dto.ItemPedidoDTO;
import com.lanchonete.api.dto.PedidoDTO;
import com.lanchonete.api.entity.*;
import com.lanchonete.api.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    public PedidoDTO criarPedido(CriarPedidoDTO criarPedidoDTO) {
        Cliente cliente = clienteRepository.findById(criarPedidoDTO.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Funcionario funcionario = funcionarioRepository.findById(criarPedidoDTO.getFuncionarioId())
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFuncionario(funcionario);
        pedido.setDataPedido(LocalDateTime.now());

        Double valorTotal = 0.0;
        List<ItemPedido> itens = new java.util.ArrayList<>();

        for (CriarPedidoDTO.ItemPedidoRequestDTO itemDTO : criarPedidoDTO.getItens()) {
            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setProduto(produto);
            itemPedido.setQuantidade(itemDTO.getQuantidade());
            itemPedido.setPrecoUnitario(produto.getPreco());
            itemPedido.setPedido(pedido);

            itens.add(itemPedido);
            valorTotal += itemPedido.getSubtotal();
        }

        pedido.setItens(itens);
        pedido.setValorTotal(valorTotal);
        pedido = pedidoRepository.save(pedido);

        return converterParaDTO(pedido);
    }

    public List<PedidoDTO> listarPedidos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .collect(Collectors.toList());
    }

    public PedidoDTO obterPedidoPorId(Long id) {
        return pedidoRepository.findById(id)
                .map(this::converterParaDTO)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    public void deletarPedido(Long id) {
        pedidoRepository.deleteById(id);
    }

    private PedidoDTO converterParaDTO(Pedido pedido) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId(pedido.getId());
        dto.setDataPedido(pedido.getDataPedido());
        dto.setValorTotal(pedido.getValorTotal());
        dto.setClienteId(pedido.getCliente().getId());
        dto.setClienteNome(pedido.getCliente().getNome());
        dto.setFuncionarioId(pedido.getFuncionario().getId());
        dto.setFuncionarioNome(pedido.getFuncionario().getNome());

        List<ItemPedidoDTO> itensDTO = pedido.getItens().stream()
                .map(item -> new ItemPedidoDTO(
                        item.getId(),
                        item.getQuantidade(),
                        item.getPrecoUnitario(),
                        item.getProduto().getId(),
                        item.getProduto().getNome(),
                        item.getSubtotal()
                ))
                .collect(Collectors.toList());

        dto.setItens(itensDTO);
        return dto;
    }
}
