package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.CorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CorRepository extends JpaRepository<CorModel, Integer> {
    boolean existsByNome(String nome);
}
