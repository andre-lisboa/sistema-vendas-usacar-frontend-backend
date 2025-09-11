package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RelatorioVendasDTO {
    private String nomeVendedor;
    private String cpfVendedor;
    private Long quantidadeVendas;
    private BigDecimal valorTotalVendido;
    private List<VendaDetalheDTO> vendas;
}
