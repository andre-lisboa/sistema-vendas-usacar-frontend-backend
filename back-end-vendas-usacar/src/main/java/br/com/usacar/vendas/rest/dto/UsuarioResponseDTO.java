package br.com.usacar.vendas.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioResponseDTO {
    private Integer id;
    private String nome;
    private String cpf;
    private String email;
    private String perfil;  // Apenas o nome do perfil, sem senha
}
