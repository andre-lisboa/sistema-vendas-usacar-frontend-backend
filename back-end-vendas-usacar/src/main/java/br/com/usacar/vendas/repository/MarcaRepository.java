package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.MarcaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarcaRepository extends JpaRepository<MarcaModel, Integer> {
    boolean existsByNome(String nome);
}
