package br.com.usacar.vendas.model;


import br.com.usacar.vendas.rest.dto.CarroDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

import java.time.LocalDateTime;
import java.time.Year;
import java.util.Date;

@Entity // Indica que essa classe é uma entidade JPA que será mapeada para uma tabela
@AllArgsConstructor // Gera construtor com todos os atributos
@NoArgsConstructor // Gera construtor com todos os atributos
@Data // Gera automaticamente getters, setters, equals, hashCode e toString
@Table(name = "Carro")
public class CarroModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "anofabricacao", nullable = false)
    private int anoFabricacao;

    @Column(name = "anomodelo", nullable = false)
    private int anoModelo;

    @Column(nullable = false, unique = true, length = 7)
    private String placa;

    @Column(nullable = false)
    private int quilometragem;

    @Column(name = "precocompra", nullable = false)
    private double precoCompra;

    @Column(name = "datacadastro", nullable = false)
    private LocalDateTime dataCadastro;

    @ManyToOne
    @JoinColumn(name = "modeloid", nullable = false)
    private ModeloModel modelo;

    @ManyToOne
    @JoinColumn(name = "corid", nullable = false)
    private CorModel cor;

    @ManyToOne
    @JoinColumn(name = "statusid", nullable = false)
    private StatusCarroModel status;



    /**
     * Converte a entidade CarroModel para seu correspondente DTO (CarroDTO).
     * @return Uma instância de CarroDTO com os dados mapeados a partir do CarroModel.
     */
    public CarroDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();

        // Configura mapeamentos personalizados para propriedades aninhadas
        modelMapper.typeMap(CarroModel.class, CarroDTO.class).addMappings(mapper -> {
            mapper.map(src -> src.getModelo().getId(), CarroDTO::setModeloId);
            mapper.map(src -> src.getModelo().getNome(), CarroDTO::setModeloNome);
            mapper.map(src -> src.getCor().getId(), CarroDTO::setCorId);
            mapper.map(src -> src.getCor().getNome(), CarroDTO::setCorNome);
            mapper.map(src -> src.getStatus().getId(), CarroDTO::setStatusId);
            mapper.map(src -> src.getStatus().getNome(), CarroDTO::setStatusNome);
        });

        return modelMapper.map(this, CarroDTO.class);
    }
}
