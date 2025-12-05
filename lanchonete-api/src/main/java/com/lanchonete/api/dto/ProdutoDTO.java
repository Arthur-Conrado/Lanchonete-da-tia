package com.lanchonete.api.dto;

import com.lanchonete.api.entity.CategoriaEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoDTO {
    private Long id;
    private String nome;
    private Double preco;
    private CategoriaEnum categoria;
}
