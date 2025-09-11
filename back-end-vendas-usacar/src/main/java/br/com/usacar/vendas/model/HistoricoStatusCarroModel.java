package br.com.usacar.vendas.model;


import br.com.usacar.vendas.rest.dto.HistoricoStatusCarroDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;


import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "HistoricoStatusCarro")
public class HistoricoStatusCarroModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carroid", nullable = false)
    private CarroModel carro;

    @Column(nullable = false)
    private String statusAnterior;

    @Column(nullable = false)
    private String novoStatus;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false)
    private String usuarioResponsavel;

    public HistoricoStatusCarroDTO toDTO() {
        ModelMapper mm = new ModelMapper();
        return mm.map(this, HistoricoStatusCarroDTO.class);
    }
}
