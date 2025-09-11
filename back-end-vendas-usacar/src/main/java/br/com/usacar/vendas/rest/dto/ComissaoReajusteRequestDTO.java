package br.com.usacar.vendas.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;


@Data
public class ComissaoReajusteRequestDTO {
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataInicio;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataFim;

    private double valorMinimoTotalVendas;
    private double percentualReajuste;
    private boolean simulacao;

}
