package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class ComissaoVendedorDTO {
    private String vendedor;
    private Long quantidadeVendas;
    private double valorTotalVendido;
    private double valorTotalComissao;;
}
