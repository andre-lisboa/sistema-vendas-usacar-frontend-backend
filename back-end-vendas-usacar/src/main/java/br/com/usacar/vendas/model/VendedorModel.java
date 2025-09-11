package br.com.usacar.vendas.model;


import br.com.usacar.vendas.rest.dto.VendedorDTO;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CPF;
import org.modelmapper.ModelMapper;

import java.time.LocalDate;
import java.util.Date;


@AllArgsConstructor
@NoArgsConstructor

@Entity
@Data
@Table(name = "Vendedor")
public class VendedorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome", length = 128, nullable = false)
    @NotNull(message = "O nome não pode ser nulo.")
    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    @Column(name = "cpf", length = 11, nullable = false, unique = true)
    @CPF(message = "CPF Inválido!")
    @Length(min = 11, max = 11, message = "O CPF deve conter exatamente 11 caracteres.")
    private String cpf;

    @Column(name = "telefone", length = 11, nullable = false)
    @Length(min = 11, max = 11, message = "O telefone deve conter exatamente 11 caracteres. Ex.: 79981130366")
    @NotNull(message = "O telefone não pode ser nulo.")
    @NotBlank(message = "O telefone é obrigatório.")
    private String telefone;

    @Column(name = "email", length = 255, nullable = false)
    @NotNull(message = "O email não pode ser nulo.")
    @NotBlank(message = "O email é obrigatório.")
    @Email
    private String email;

    @Column(nullable = false)
    @Temporal(TemporalType.DATE)
    private LocalDate dataAdmissao;

    @Temporal(TemporalType.DATE)
    @PastOrPresent
    private LocalDate dataDemissao;

    @Column(nullable = false)
    private String senha;

    /**
     * Converte a entidade VendedorModel para seu correspondente DTO (VendedorDTO).
     *
     * @return Uma instância de VendedorDTO com os dados mapeados a partir do VendedorModel.
     */

    public VendedorDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, VendedorDTO.class);
    }
}
