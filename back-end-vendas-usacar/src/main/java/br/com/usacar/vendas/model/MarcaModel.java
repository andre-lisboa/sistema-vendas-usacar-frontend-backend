package br.com.usacar.vendas.model;


import br.com.usacar.vendas.rest.dto.MarcaDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
@Table(name = "Marca")
public class MarcaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String nome;


    /**
     * Converte a entidade MarcaModel para seu correspondente DTO (MarcaDTO).
     *
     * @return Uma instância de MarcaDTO com os dados mapeados a partir do MarcaModel.
     */
    public MarcaDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, MarcaDTO.class);
    }
}
