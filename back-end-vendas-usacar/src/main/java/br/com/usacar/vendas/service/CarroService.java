package br.com.usacar.vendas.service;


import br.com.usacar.vendas.exception.*;
import br.com.usacar.vendas.model.CarroModel;
import br.com.usacar.vendas.model.HistoricoStatusCarroModel;
import br.com.usacar.vendas.model.StatusCarroModel;
import br.com.usacar.vendas.repository.CarroRepository;
import br.com.usacar.vendas.repository.HistoricoStatusCarroRepository;
import br.com.usacar.vendas.repository.StatusCarroRepository;
import br.com.usacar.vendas.repository.VendaRepository;
import br.com.usacar.vendas.rest.dto.AtualizarStatusResponseDTO;
import br.com.usacar.vendas.rest.dto.CarroDTO;
import br.com.usacar.vendas.rest.dto.CarroEstoqueDTO;
import br.com.usacar.vendas.rest.dto.HistoricoStatusCarroDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarroService {

    @Autowired
    private CarroRepository carroRepository;

    @Autowired
    private StatusCarroRepository statusCarroRepository;

    @Autowired
    private HistoricoStatusCarroRepository historicoRepository;

    @Autowired
    private VendaRepository vendaRepository;

    // MÉTODOS BÁSICOS

    @Transactional(readOnly = true)
    public CarroDTO obterPorId(Integer id) {
        CarroModel carro = carroRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Carro com ID " + id + " não encontrado."));
        return carro.toDTO();
    }

    @Transactional(readOnly = true)
    public List<CarroDTO> obterTodos() {
        List<CarroModel> carros = carroRepository.findAll();
        return carros.stream()
                .map(CarroModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CarroDTO salvar(CarroModel novoCarro) {
        try {
            if (carroRepository.existsByPlaca(novoCarro.getPlaca())) {
                throw new ConstraintException("Já existe um Carro com essa placa " + novoCarro.getPlaca() + " na base de dados!");
            }
            return carroRepository.save(novoCarro).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o Carro " + novoCarro.getPlaca() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao salvar o Carro " + novoCarro.getPlaca() + ".");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o Carro " + novoCarro.getPlaca() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar o Carro " + novoCarro.getPlaca() + ". Falha na conexão com o banco de dados!");
        }
    }

    @Transactional
    public CarroDTO atualizar(CarroModel carroExistente) {
        try {
            if (!carroRepository.existsByPlaca(carroExistente.getPlaca())) {
                throw new ConstraintException("O Carro com essa placa " + carroExistente.getPlaca() + " não existe na base de dados!");
            }
            return carroRepository.save(carroExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar o Carro " + carroExistente.getPlaca() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao atualizar o Carro " + carroExistente.getPlaca() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar o Carro " + carroExistente.getPlaca() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar o Carro " + carroExistente.getPlaca() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar o Carro " + carroExistente.getPlaca() + ". Não encontrado no banco de dados!");
        }
    }

    @Transactional
    public void deletar(CarroModel carroExistente) {
        try {
            if (!carroRepository.existsById(carroExistente.getId())) {
                throw new ConstraintException("Carro inexistente na base de dados!");
            }
            carroRepository.delete(carroExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o carro " + carroExistente.getPlaca() + " !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar o carro " + carroExistente.getPlaca() + ": Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o carro " + carroExistente.getPlaca() + ". Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar o carro " + carroExistente.getPlaca() + ". Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível deletar o carro " + carroExistente.getPlaca() + ". Não encontrado no banco de dados!");
        }
    }

    //MÉTODOS CONSULTAR ESTOQUE
    public List<CarroEstoqueDTO> consultarEstoque(String marca, String modelo, Integer anoFabricacao,
                                                  String cor, Integer kmMaxima, String status) {
        return carroRepository.filtrarEstoque(marca, modelo, anoFabricacao, cor, kmMaxima, status);
    }

    // MÉTODOS DE STATUS E HISTÓRICO

    @Transactional
    public HistoricoStatusCarroDTO alterarStatus(Integer carroId, Integer novoStatusId, String usuarioResponsavel) {
        try {
            CarroModel carro = carroRepository.findById(carroId)
                    .orElseThrow(() -> new ObjectNotFoundException("Carro com ID " + carroId + " não encontrado."));

            StatusCarroModel novoStatus = statusCarroRepository.findById(novoStatusId)
                    .orElseThrow(() -> new ObjectNotFoundException("Status com ID " + novoStatusId + " não encontrado."));

            String statusAnterior = carro.getStatus() != null ? carro.getStatus().getNome() : "-";

            carro.setStatus(novoStatus);
            carroRepository.save(carro);

            HistoricoStatusCarroModel historico = new HistoricoStatusCarroModel();
            historico.setCarro(carro);
            historico.setStatusAnterior(statusAnterior);
            historico.setNovoStatus(novoStatus.getNome());
            historico.setDataHora(LocalDateTime.now());
            historico.setUsuarioResponsavel(usuarioResponsavel != null ? usuarioResponsavel : "-");

            HistoricoStatusCarroModel salvo = historicoRepository.save(historico);

            return salvo.toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível alterar o status do carro com ID " + carroId + ".");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro de restrição de integridade ao alterar status do carro.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Violação de regra de negócio ao alterar status do carro.");
        } catch (SQLException e) {
            throw new SQLException("Erro! Falha na conexão com o banco ao alterar status do carro.");
        } catch (Exception e) {
            throw new RuntimeException("Erro inesperado ao alterar status do carro: " + e.getMessage(), e);
        }
    }

    @Transactional(readOnly = true)
    public List<HistoricoStatusCarroDTO> obterHistoricoStatus(Integer carroId) {
        try {
            List<HistoricoStatusCarroModel> historicos = historicoRepository.findByCarroIdOrderByDataHoraDesc(carroId);
            return historicos.stream()
                    .map(h -> {
                        HistoricoStatusCarroDTO dto = h.toDTO();
                        dto.setCarroId(h.getCarro().getId());
                        return dto;
                    })
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new RuntimeException("Erro ao obter histórico de status do carro: " + e.getMessage(), e);
        }
    }

    // ================= MÉTODO ATUALIZAR STATUS =================
    @Transactional
    public AtualizarStatusResponseDTO atualizarStatus(Integer carroId, String novoStatus) {
        CarroModel carro = carroRepository.findById(carroId)
                .orElseThrow(() -> new ObjectNotFoundException("Carro não encontrado"));

        // 🔒 Regra: só pode marcar como vendido se existir venda
        if ("Vendido".equalsIgnoreCase(novoStatus)) {
            boolean temVenda = vendaRepository.existsByCarroId(carroId);
            if (!temVenda) {
                throw new BusinessRuleException("Não é possível marcar como 'Vendido' sem uma venda associada.");
            }
        }

        // 🔒 Regra: não pode reverter de Vendido para outro status
        if ("Vendido".equalsIgnoreCase(carro.getStatus().getNome())) {
            throw new BusinessRuleException("Carro já está vendido e não pode voltar para outro status.");
        }

        // Atualiza o status do carro
        StatusCarroModel statusEntity = statusCarroRepository.findByNome(novoStatus)
                .orElseThrow(() -> new ObjectNotFoundException("Status '" + novoStatus + "' não encontrado."));
        carro.setStatus(statusEntity);
        carroRepository.save(carro);

        return new AtualizarStatusResponseDTO(
                "Status atualizado com sucesso.",
                carro.getId(),
                carro.getStatus().getNome()
        );
    }

}