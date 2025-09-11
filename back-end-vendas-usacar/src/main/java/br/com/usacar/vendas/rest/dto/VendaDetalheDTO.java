package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class VendaDetalheDTO {
    private Integer id;
    private LocalDate data;
    private String cliente;
    private String veiculo;
    private double valor;
}
