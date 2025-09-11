package br.com.usacar.vendas.model;


import br.com.usacar.vendas.rest.dto.ModeloDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;


@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
@Table(name = "Modelo")
public class ModeloModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 255)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "marcaid", nullable = false)
    private MarcaModel marca;


    /**
     * Converte a entidade ModeloModel para seu correspondente DTO (ModeloDTO).
     *
     * @return Uma instância de ModeloDTO com os dados mapeados a partir do ModeloModel.
     */

    public ModeloDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, ModeloDTO.class);
    }
}
