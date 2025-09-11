package br.com.usacar.vendas.rest.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class CarroEstoqueDTO {
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private int anoModelo;
    private String placa;
    private int quilometragem;
    private double precoCompra;
    private String cor;
    private String status;
}
