package br.com.usacar.vendas.rest.dto;


import lombok.Data;

import java.util.Date;

@Data
public class VendedorDTO {
    private Integer id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private Date dataAdmissao;
    private Date dataDemissao;
    private String senha;
}
