package br.com.usacar.vendas.rest.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;
@Data
public class VendedorRequestDTO {
    @NotBlank
    private String nome;

    @NotBlank
    @CPF
    private String cpf;

    @NotBlank
    private String telefone;

    @Email
    private String email;

    @PastOrPresent
    private LocalDate dataAdmissao;

    @Size(min = 8)
    @Pattern(regexp = ".*[0-9].*", message = "Deve conter ao menos 1 número")
    @Pattern(regexp = ".*[!@#$%^&*()].*", message = "Deve conter ao menos 1 caractere especial")
    private String senha;
}
