package br.com.usacar.vendas.rest.dto;

import lombok.Data;

@Data
public class ModeloDTO {
    private Integer id;
    private String nome;
    private Integer marcaId;
}
