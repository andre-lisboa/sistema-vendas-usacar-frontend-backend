package br.com.usacar.vendas.rest.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class CarroDTO {
    private Integer id;
    private int anoFabricacao;
    private int anoModelo;
    private String placa;
    private int quilometragem;
    private double precoCompra;
    private LocalDateTime dataCadastro;

    // Campos do Modelo
    private Integer modeloId;
    private String modeloNome;

    // Campos da Cor
    private Integer corId;
    private String corNome;

    // Campos do Status
    private Integer statusId;
    private String statusNome;
}