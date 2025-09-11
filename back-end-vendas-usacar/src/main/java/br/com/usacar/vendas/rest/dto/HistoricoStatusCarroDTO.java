package br.com.usacar.vendas.rest.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class HistoricoStatusCarroDTO {
    private Integer id;
    private Integer carroId;
    private String statusAnterior;
    private String novoStatus;
    private LocalDateTime dataHora;
    private String usuarioResponsavel;
}
