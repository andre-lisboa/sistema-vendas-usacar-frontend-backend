package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.CarroModel;
import br.com.usacar.vendas.rest.dto.CarroEstoqueDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarroRepository extends JpaRepository<CarroModel, Integer> {
    boolean existsByPlaca(String placa);
    @Query("""
        SELECT new br.com.usacar.vendas.rest.dto.CarroEstoqueDTO(
            c.modelo.marca.nome,
            c.modelo.nome,
            c.anoFabricacao,
            c.anoModelo,
            c.placa,
            c.quilometragem,
            c.precoCompra,
            c.cor.nome,
            c.status.nome
        )
        FROM CarroModel c
        WHERE (:marca IS NULL OR c.modelo.marca.nome = :marca)
          AND (:modelo IS NULL OR c.modelo.nome = :modelo)
          AND (:anoFabricacao IS NULL OR c.anoFabricacao = :anoFabricacao)
          AND (:cor IS NULL OR c.cor.nome = :cor)
          AND (:kmMaxima IS NULL OR c.quilometragem <= :kmMaxima)
          AND (:status IS NULL OR c.status.nome = :status)
          AND (c.status.nome = 'Disponível' OR :status IS NOT NULL)
    """)
    List<CarroEstoqueDTO> filtrarEstoque(
            @Param("marca") String marca,
            @Param("modelo") String modelo,
            @Param("anoFabricacao") Integer anoFabricacao,
            @Param("cor") String cor,
            @Param("kmMaxima") Integer kmMaxima,
            @Param("status") String status
    );
}
