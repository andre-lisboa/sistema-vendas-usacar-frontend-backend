package br.com.usacar.vendas.model;


import br.com.usacar.vendas.rest.dto.StatusCarroDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;


@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
@Table(name = "StatusCarro")
public class StatusCarroModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String nome;

    /**
     * Converte a entidade StatusCarroModel para seu correspondente DTO (StatusCarroDTO).
     *
     * @return Uma instância de StatusCarroDTO com os dados mapeados a partir do StatusCarroModel.
     */
    public StatusCarroDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, StatusCarroDTO.class);
    }
}
