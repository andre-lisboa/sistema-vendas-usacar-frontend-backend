package br.com.usacar.vendas.service;


import br.com.usacar.vendas.model.StatusCarroModel;
import br.com.usacar.vendas.repository.StatusCarroRepository;
import br.com.usacar.vendas.rest.dto.StatusCarroDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço responsável pelas operações de negócio relacionadas ao StatusCarro.
 */

@Service
public class StatusCarroService {
    @Autowired
    private StatusCarroRepository statusCarroRepository;

    /**
     * Obtém um status de carro pelo ID.
     *
     * @param id ID do status.
     * @return StatusCarroDTO representando o status encontrado.
     */
    public StatusCarroDTO obterPorId(Integer id) {
        try {
            StatusCarroModel status = statusCarroRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Status do carro não encontrado"));
            return status.toDTO();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar status do carro por ID: " + e.getMessage(), e);
        }
    }

    /**
     * Obtém todos os status de carro cadastrados.
     *
     * @return Lista de StatusCarroDTO.
     */
    public List<StatusCarroDTO> obterTodos() {
        try {
            return statusCarroRepository.findAll()
                    .stream()
                    .map(StatusCarroModel::toDTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Erro ao buscar todos os status de carro: " + e.getMessage(), e);
        }
    }

    /**
     * Salva um novo status de carro.
     *
     * @param novoStatusCarro Entidade com os dados a serem salvos.
     * @return StatusCarroDTO representando o status salvo.
     */
    public StatusCarroDTO salvar(StatusCarroModel novoStatusCarro) {
        try {
            StatusCarroModel salvo = statusCarroRepository.save(novoStatusCarro);
            return salvo.toDTO();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar status do carro: " + e.getMessage(), e);
        }
    }

    /**
     * Atualiza um status de carro existente.
     *
     * @param statusCarroExistente Entidade com os dados atualizados.
     * @return StatusCarroDTO atualizado.
     */
    public StatusCarroDTO atualizar(StatusCarroModel statusCarroExistente) {
        try {
            if (!statusCarroRepository.existsById(statusCarroExistente.getId())) {
                throw new RuntimeException("Status do carro não encontrado");
            }
            StatusCarroModel atualizado = statusCarroRepository.save(statusCarroExistente);
            return atualizado.toDTO();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao atualizar status do carro: " + e.getMessage(), e);
        }
    }

    /**
     * Deleta um status de carro.
     *
     * @param statusCarroExistente Entidade a ser deletada.
     */
    public void deletar(StatusCarroModel statusCarroExistente) {
        try {
            if (!statusCarroRepository.existsById(statusCarroExistente.getId())) {
                throw new RuntimeException("Status do carro não encontrado");
            }
            statusCarroRepository.delete(statusCarroExistente);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao deletar status do carro: " + e.getMessage(), e);
        }
    }
}
