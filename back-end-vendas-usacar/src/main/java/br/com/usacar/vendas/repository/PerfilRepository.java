package br.com.usacar.vendas.repository;

import br.com.usacar.vendas.model.PerfilModel;
import br.com.usacar.vendas.model.UsuarioModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface PerfilRepository extends JpaRepository<PerfilModel, Integer> {
    Optional<PerfilModel> findByNome(String nome);

    // Para listar usuários de um perfil
    @Query("SELECT u FROM UsuarioModel u WHERE u.perfil.id = :perfilId")
    List<UsuarioModel> findUsuariosByPerfilId(@Param("perfilId") Integer perfilId);

    // (opcional) se quiser apenas contar usuários
    // @Query("SELECT COUNT(u) FROM UsuarioModel u WHERE u.perfil.id = :perfilId")
    // Long countUsuariosByPerfilId(@Param("perfilId") Integer perfilId);
}