package com.lanchonete.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CriarPedidoDTO {
    private Long clienteId;
    private Long funcionarioId;
    private List<ItemPedidoRequestDTO> itens;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemPedidoRequestDTO {
        private Long produtoId;
        private Integer quantidade;
    }
}
