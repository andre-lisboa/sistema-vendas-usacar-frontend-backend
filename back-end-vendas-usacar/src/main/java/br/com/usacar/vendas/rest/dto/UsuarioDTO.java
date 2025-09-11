package br.com.usacar.vendas.rest.dto;

import lombok.Data;

@Data
public class UsuarioDTO {
    private Integer id;
    private String nome;
    private String cpf;
    private String email;
    private PerfilDTO perfil;  // 👈 Objeto detalhado
}
