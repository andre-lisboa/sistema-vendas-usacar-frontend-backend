package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class HistoricoVendaDTO {
    private LocalDate dataVenda;
    private double valorVenda;
    private double valorComissao;
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private int anoModelo;
    private String placa;
    private String cor;
    private String vendedor;
}
