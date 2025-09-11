package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.VendedorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendedorRepository extends JpaRepository<VendedorModel, Integer> {
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}
