package br.com.usacar.vendas.rest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AlteracaoStatusRequestDTO {
    @NotNull(message = "Novo status ID é obrigatório")
    private Integer novoStatusId;

    private String usuarioResponsavel;  // pode ser opcional
}
