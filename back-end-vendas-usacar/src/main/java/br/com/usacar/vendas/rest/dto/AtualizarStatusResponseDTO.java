package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
@Data
public class AtualizarStatusResponseDTO {
    private String mensagem;
    private Integer carroId;
    private String statusAtual;
}
