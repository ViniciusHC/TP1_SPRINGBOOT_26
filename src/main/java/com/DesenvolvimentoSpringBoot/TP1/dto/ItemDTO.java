package com.DesenvolvimentoSpringBoot.TP1.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class ItemDTO {

    private Long id;
    private String nome;
    private Double preco;
    private String categoria;
}
