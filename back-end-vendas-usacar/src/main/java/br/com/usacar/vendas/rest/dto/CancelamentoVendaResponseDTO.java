package br.com.usacar.vendas.rest.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CancelamentoVendaResponseDTO {
    private String mensagem;
    private Integer carroId;
    private String statusRestaurado;
}
