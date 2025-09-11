package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class RankingMarcaDTO {
    private String marca;
    private Long quantidadeVendida;
    private double valorTotalVendido;
    private double ticketMedio;
}
