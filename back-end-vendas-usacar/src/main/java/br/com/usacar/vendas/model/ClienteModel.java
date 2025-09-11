package br.com.usacar.vendas.model;

import br.com.usacar.vendas.rest.dto.ClienteDTO;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CPF;
import org.modelmapper.ModelMapper;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "Cliente")
public class ClienteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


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

    //@Past(message = "A data informada não deverá ser menor que a data atual.")


    private LocalDate dataCadastro;

    /**
     * Converte a entidade ClienteModel para seu correspondente DTO (ClienteDTO).
     *
     * @return Uma instância de ClienteDTO com os dados mapeados a partir do ClienteModel.
     */
    public ClienteDTO toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, ClienteDTO.class);
    }
}
