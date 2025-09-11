package br.com.usacar.vendas.model;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "comissao")
public class ComissaoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private double valor;

    @Column(nullable = false)
    private LocalDate data;

    // Relacionamento com Venda
    @ManyToOne
    @JoinColumn(name = "venda_id", nullable = false)
    private VendaModel venda;

    // Se quiser converter p/ DTO
    public br.com.usacar.vendas.rest.dto.ComissaoDTO toDTO() {
        br.com.usacar.vendas.rest.dto.ComissaoDTO dto = new br.com.usacar.vendas.rest.dto.ComissaoDTO();
        dto.setVendedor(venda.getVendedor().getNome());
        dto.setValorTotalVendas(venda.getValorVenda());
        dto.setComissaoAnterior(this.valor);
        dto.setComissaoReajustada(this.valor); // inicialmente igual, até reajuste
        return dto;
    }
}

