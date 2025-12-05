package com.lanchonete.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedidoDTO {
    private Long id;
    private Integer quantidade;
    private Double precoUnitario;
    private Long produtoId;
    private String produtoNome;
    private Double subtotal;
}
