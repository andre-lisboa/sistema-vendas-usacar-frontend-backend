package br.com.usacar.vendas.rest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilDTO {
    private Integer id;
    @NotBlank(message = "Nome é obrigatório")
    private String nome;
    private String descricao;

}
