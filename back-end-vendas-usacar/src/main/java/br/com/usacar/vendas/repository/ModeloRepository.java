package br.com.usacar.vendas.repository;


import br.com.usacar.vendas.model.ModeloModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModeloRepository extends JpaRepository<ModeloModel, Integer> {
    boolean existsByNome(String nome);
}
