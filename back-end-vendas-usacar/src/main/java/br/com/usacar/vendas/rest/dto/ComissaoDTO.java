package br.com.usacar.vendas.rest.dto;


import lombok.Data;

@Data
public class ComissaoDTO {
    private String vendedor;
    private double valorTotalVendas;
    private double comissaoAnterior;
    private double comissaoReajustada;
}
