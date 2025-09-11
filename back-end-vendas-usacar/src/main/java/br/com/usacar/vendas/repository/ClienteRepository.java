package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.ClienteModel;
import br.com.usacar.vendas.rest.dto.HistoricoVendaDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ClienteRepository extends JpaRepository<ClienteModel, Integer> {

    boolean existsByTelefone(String telefone);
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);

    // ✅ NOVOS MÉTODOS necessários para as validações
    Optional<ClienteModel> findByCpf(String cpf);
    Optional<ClienteModel> findByEmail(String email);
    Optional<ClienteModel> findByTelefone(String telefone);

    @Query("""
        SELECT new br.com.usacar.vendas.rest.dto.HistoricoVendaDTO(
            v.dataVenda, v.valorVenda, v.valorComissao,
            c.modelo.marca.nome, c.modelo.nome,
            c.anoFabricacao, c.anoModelo, c.placa, c.cor.nome,
            vend.nome
        )
        FROM VendaModel v
        JOIN v.carro c
        JOIN v.vendedor vend
        WHERE v.cliente.id = :clienteId
          AND v.status = 'FINALIZADA'
    """)
    List<HistoricoVendaDTO> buscarHistoricoVendas(@Param("clienteId") Integer clienteId);
}
