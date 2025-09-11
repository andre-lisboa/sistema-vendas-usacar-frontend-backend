package br.com.usacar.vendas.service;


import br.com.usacar.vendas.exception.*;
import br.com.usacar.vendas.model.MarcaModel;
import br.com.usacar.vendas.repository.MarcaRepository;
import br.com.usacar.vendas.rest.dto.MarcaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository marcaRepository;

    @Transactional(readOnly = true)
    public MarcaDTO obterPorId(Integer id) {
        MarcaModel marca = marcaRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Marca com ID " + id + " não encontrada."));
        return marca.toDTO();
    }

    @Transactional(readOnly = true)
    public List<MarcaDTO> obterTodos() {
        List<MarcaModel> marcas = marcaRepository.findAll();
        return marcas.stream()
                .map(MarcaModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public MarcaDTO salvar(MarcaModel novaMarca) {
        try {
            if (marcaRepository.existsByNome(novaMarca.getNome())) {
                throw new ConstraintException("Já existe uma Marca com esse nome " + novaMarca.getNome() + " na base de dados!");
            }
            return marcaRepository.save(novaMarca).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar a Marca " + novaMarca.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar a Marca " + novaMarca.getNome() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar a Marca " + novaMarca.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar a Marca " + novaMarca.getNome() + ". Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public MarcaDTO atualizar(MarcaModel marcaExistente) {
        try {
            if (!marcaRepository.existsByNome(marcaExistente.getNome())) {
                throw new ConstraintException("A Marca com esse nome " + marcaExistente.getNome() + " não existe na base de dados!");
            }
            return marcaRepository.save(marcaExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar a Marca " + marcaExistente.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar a Marca " + marcaExistente.getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar a Marca " + marcaExistente.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar a Marca " + marcaExistente.getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar a Marca " + marcaExistente.getNome() + ". Não encontrada no banco de dados!");
        }
    }

    @Transactional
    public void deletar(MarcaModel marcaExistente) {
        try {
            if (!marcaRepository.existsById(marcaExistente.getId())) {
                throw new ConstraintException("Marca inexistente na base de dados!");
            }
            marcaRepository.delete(marcaExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar a Marca " + marcaExistente.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar a Marca " + marcaExistente.getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar a Marca " + marcaExistente.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar a Marca " + marcaExistente.getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar a Marca " + marcaExistente.getNome() + ". Não encontrada no banco de dados!");
        }
    }
}

