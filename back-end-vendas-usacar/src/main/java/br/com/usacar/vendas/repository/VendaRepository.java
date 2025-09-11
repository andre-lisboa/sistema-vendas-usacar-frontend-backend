package br.com.usacar.vendas.repository;


import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.rest.dto.ComissaoVendedorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

import java.util.List;



@Repository
public interface VendaRepository extends JpaRepository<VendaModel, Integer> {

    List<VendaModel> findByDataVendaBetween(LocalDate inicio, LocalDate fim);

    // ✅ Método usado no VendedorService
    List<VendaModel> findByDataVendaBetweenAndStatus(LocalDate inicio, LocalDate fim, String status);
                 boolean existsByCarroId(Integer carroId);
    @Query("""
       SELECT v FROM VendaModel v 
       JOIN FETCH v.vendedor vend
       JOIN FETCH v.cliente cli
       JOIN FETCH v.carro car
       WHERE v.status = 'FINALIZADA'
         AND v.dataVenda BETWEEN :dataInicio AND :dataFim
       """)
    List<VendaModel> findVendasFinalizadasPorPeriodo(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim);

    @Query("SELECT new br.com.usacar.vendas.rest.dto.ComissaoVendedorDTO(" +
            "v.vendedor.nome, " +
            "COUNT(v), " +
            "COALESCE(SUM(v.valorVenda), 0), " +
            "COALESCE(SUM(v.valorComissao), 0)" +
            ") " +
            "FROM VendaModel v " +
            "WHERE v.status = br.com.usacar.vendas.model.StatusVenda.FINALIZADA " +
            "AND v.dataVenda BETWEEN :dataInicio AND :dataFim " +
            "GROUP BY v.vendedor.nome")
    List<ComissaoVendedorDTO> calcularComissoesPorPeriodo(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim);
}
