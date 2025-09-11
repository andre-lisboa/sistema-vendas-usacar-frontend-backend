package br.com.usacar.vendas.service;


import br.com.usacar.vendas.exception.*;
import br.com.usacar.vendas.model.ModeloModel;
import br.com.usacar.vendas.repository.ModeloRepository;
import br.com.usacar.vendas.rest.dto.ModeloDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModeloService {

    @Autowired
    private ModeloRepository modeloRepository;

    @Transactional(readOnly = true)
    public ModeloDTO obterPorId(Integer id) {
        ModeloModel modelo = modeloRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Modelo com ID " + id + " não encontrado."));
        return modelo.toDTO();
    }

    @Transactional(readOnly = true)
    public List<ModeloDTO> obterTodos() {
        List<ModeloModel> modelos = modeloRepository.findAll();
        return modelos.stream()
                .map(ModeloModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ModeloDTO salvar(ModeloModel novoModelo) {
        try {
            if (modeloRepository.existsByNome(novoModelo.getNome())) {
                throw new ConstraintException("Já existe um Modelo com esse nome " + novoModelo.getNome() + " na base de dados!");
            }
            return modeloRepository.save(novoModelo).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o Modelo " + novoModelo.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar o Modelo " + novoModelo.getNome() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o Modelo " + novoModelo.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar o Modelo " + novoModelo.getNome() + ". Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public ModeloDTO atualizar(ModeloModel modeloExistente) {
        try {
            if (!modeloRepository.existsByNome(modeloExistente.getNome())) {
                throw new ConstraintException("O Modelo com esse nome " + modeloExistente.getNome() + " não existe na base de dados!");
            }
            return modeloRepository.save(modeloExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar o Modelo " + modeloExistente.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar o Modelo " + modeloExistente.getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar o Modelo " + modeloExistente.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar o Modelo " + modeloExistente.getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar o Modelo " + modeloExistente.getNome() + ". Não encontrado no banco de dados!");
        }
    }

    @Transactional
    public void deletar(ModeloModel modeloExistente) {
        try {
            if (!modeloRepository.existsById(modeloExistente.getId())) {
                throw new ConstraintException("Modelo inexistente na base de dados!");
            }
            modeloRepository.delete(modeloExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o Modelo " + modeloExistente.getNome() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar o Modelo " + modeloExistente.getNome() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o Modelo " + modeloExistente.getNome() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar o Modelo " + modeloExistente.getNome() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar o Modelo " + modeloExistente.getNome() + ". Não encontrado no banco de dados!");
        }
    }
}
