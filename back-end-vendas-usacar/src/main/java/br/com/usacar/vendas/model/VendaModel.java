package br.com.usacar.vendas.model;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import br.com.usacar.vendas.rest.dto.VendaDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

import java.time.LocalDate;



@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
@Table(name = "Venda")
public class VendaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, name = "datavenda")
    private LocalDate dataVenda;

    @Column(nullable = false, name = "valorvenda")
    private double valorVenda;

    @Column(nullable = false, name = "valorcomissao")
    private double valorComissao;

    @ManyToOne
    @JoinColumn(name = "carroID", nullable = false)
    private CarroModel carro;

    @ManyToOne
    @JoinColumn(name = "clienteID", nullable = false)
    private ClienteModel cliente;

    @ManyToOne
    @JoinColumn(name = "vendedorID", nullable = false)
    private VendedorModel vendedor;

    @Enumerated(EnumType.STRING) // ✅ Annotation para mapear ENUM como String
    @Column(nullable = false)
    private StatusVenda status; // ✅ Agora usando o ENUM StatusVenda

    /**
     * Converte a entidade VendaModel para seu correspondente DTO (VendaDTO).
     *
     * @return Uma instância de VendaDTO com os dados mapeados a partir do VendaModel.
     */
    public VendaDTO toDTO() {
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, VendaDTO.class);
    }
}
