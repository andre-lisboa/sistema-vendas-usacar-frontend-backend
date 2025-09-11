package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.rest.dto.RankingMarcaDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RelatorioRepository extends JpaRepository<VendaModel, Integer> {

    @Query("""
        SELECT new br.com.usacar.vendas.rest.dto.RankingMarcaDTO(
            c.modelo.marca.nome,
            COUNT(v),
            SUM(v.valorVenda),
            (SUM(v.valorVenda) / COUNT(v))
        )
        FROM VendaModel v
        JOIN v.carro c
        WHERE v.status = 'FINALIZADA'
          AND (:dataInicio IS NULL OR v.dataVenda >= :dataInicio)
          AND (:dataFim IS NULL OR v.dataVenda <= :dataFim)
        GROUP BY c.modelo.marca.nome
        ORDER BY COUNT(v) DESC
    """)
    List<RankingMarcaDTO> rankingMarcas(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
}
