package br.com.usacar.vendas.repository;


import br.com.usacar.vendas.model.ComissaoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ComissaoRepository extends JpaRepository<ComissaoModel, Integer> {
    List<ComissaoModel> findByDataBetween(LocalDate inicio, LocalDate fim);
}
