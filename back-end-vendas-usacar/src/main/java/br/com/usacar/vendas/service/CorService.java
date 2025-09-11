package br.com.usacar.vendas.service;

import br.com.usacar.vendas.exception.*;
import br.com.usacar.vendas.model.CorModel;
import br.com.usacar.vendas.repository.CorRepository;
import br.com.usacar.vendas.rest.dto.CorDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CorService {

    @Autowired
    private CorRepository corRepository;

    @Transactional(readOnly = true)
    public CorDTO obterPorId(Integer id) {
        CorModel cor = corRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Cor com ID " + id + " não encontrada."));
        return cor.toDTO();
    }

    @Transactional(readOnly = true)
    public List<CorDTO> obterTodos() {
        List<CorModel> cores = corRepository.findAll();
        return cores.stream()
                .map(CorModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CorDTO salvar(CorModel novaCor) {
        try {
            if (corRepository.existsByNome(novaCor.getNome())) {
                throw new ConstraintException("Já existe uma Cor com esse nome " + novaCor.getNome() + " na base de dados!");
            }
            return corRepository.save(novaCor).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar a Cor " + novaCor.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar a Cor " + novaCor.getNome() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar a Cor " + novaCor.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar a Cor " + novaCor.getNome() + ". Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public CorDTO atualizar(CorModel corExistente) {
        try {
            if (!corRepository.existsByNome(corExistente.getNome())) {
                throw new ConstraintException("A Cor com esse nome " + corExistente.getNome() + " não existe na base de dados!");
            }
            return corRepository.save(corExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar a Cor " + corExistente.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar a Cor " + corExistente.getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar a Cor " + corExistente.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar a Cor " + corExistente.getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar a Cor " + corExistente.getNome() + ". Não encontrado no banco de dados!");
        }
    }

    @Transactional
    public void deletar(CorModel corExistente) {
        try {
            if (!corRepository.existsById(corExistente.getId())) {
                throw new ConstraintException("Cor inexistente na base de dados!");
            }
            corRepository.delete(corExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar a Cor " + corExistente.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar a Cor " + corExistente.getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar a Cor " + corExistente.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar a Cor " + corExistente.getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar a Cor " + corExistente.getNome() + ". Não encontrado no banco de dados!");
        }
    }
}





