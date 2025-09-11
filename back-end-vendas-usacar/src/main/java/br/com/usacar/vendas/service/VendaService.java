package br.com.usacar.vendas.service;

import br.com.usacar.vendas.model.CarroModel;
import br.com.usacar.vendas.exception.*;
import br.com.usacar.vendas.model.StatusCarroModel;
import br.com.usacar.vendas.model.StatusVenda;
import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.repository.CarroRepository;
import br.com.usacar.vendas.repository.StatusCarroRepository;
import br.com.usacar.vendas.repository.VendaRepository;
import br.com.usacar.vendas.rest.dto.CancelamentoVendaResponseDTO;
import br.com.usacar.vendas.rest.dto.ComissaoVendedorDTO;
import br.com.usacar.vendas.rest.dto.VendaDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço responsável por gerenciar as operações relacionadas à entidade Venda.
 */
@Service
public class VendaService {
    private final VendaRepository vendaRepository;
    private final CarroRepository carroRepository;
    private final StatusCarroRepository statusCarroRepository;

    // ✅ construtor para injeção
    public VendaService(VendaRepository vendaRepository,
                        CarroRepository carroRepository,
                        StatusCarroRepository statusCarroRepository) {
        this.vendaRepository = vendaRepository;
        this.carroRepository = carroRepository;
        this.statusCarroRepository = statusCarroRepository;
    }

    /**
     * ===================== CRUD =====================
     */

    @Transactional(readOnly = true)
    public VendaDTO obterPorId(Integer id) {
        VendaModel venda = vendaRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Venda com ID " + id + " não encontrada."));
        return venda.toDTO();
    }

    @Transactional(readOnly = true)
    public List<VendaDTO> obterTodos() {
        return vendaRepository.findAll()
                .stream()
                .map(VendaModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public VendaDTO salvar(VendaModel novaVenda) {
        try {
            // ✅ Validação do status
            if (novaVenda.getStatus() == null) {
                novaVenda.setStatus(StatusVenda.PENDENTE); // Status default
            }

            // ✅ Valida regras de negócio antes de salvar
            validarVenda(novaVenda);

            return vendaRepository.save(novaVenda).toDTO();
        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar a Venda !");
        } catch (ConstraintException e) {
            throw (e.getMessage() == null || e.getMessage().isBlank())
                    ? new ConstraintException("Erro de restrição de integridade ao salvar a Venda.")
                    : e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar a Venda. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível salvar a Venda. Falha na conexão com o banco de dados!");
        }
    }

    private void validarVenda(VendaModel venda) {
        // Exemplo: Se for FINALIZADA, verificar se o carro está disponível
        if (venda.getStatus() == StatusVenda.FINALIZADA) {
            CarroModel carro = venda.getCarro();
            if (!"DISPONIVEL".equalsIgnoreCase(carro.getStatus().getNome())) {
                throw new BusinessRuleException("Carro não está disponível para venda");
            }
        }
    }

    @Transactional
    public VendaDTO atualizar(VendaModel vendaExistente) {
        try {
            if (!vendaRepository.existsById(vendaExistente.getId())) {
                throw new ConstraintException("A Venda não existe na base de dados!");
            }
            return vendaRepository.save(vendaExistente).toDTO();

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar a Venda !");
        } catch (ConstraintException e) {
            throw (e.getMessage() == null || e.getMessage().isBlank())
                    ? new ConstraintException("Erro ao atualizar a Venda: Restrição de integridade de dados.")
                    : e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar a Venda. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível atualizar a Venda. Falha na conexão com o banco de dados!");
        } catch (ObjectNotFoundException e) {
            throw new ObjectNotFoundException("Erro! Não foi possível atualizar a Venda. Não encontrada no banco de dados!");
        }
    }

    @Transactional
    public void deletar(Integer id) {
        try {
            VendaModel vendaExistente = vendaRepository.findById(id)
                    .orElseThrow(() -> new ObjectNotFoundException("Venda inexistente na base de dados!"));

            vendaRepository.delete(vendaExistente);

        } catch (DataIntegrityException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar a Venda !");
        } catch (ConstraintException e) {
            if (e.getMessage() == null || e.getMessage().isBlank()) {
                throw new ConstraintException("Erro ao deletar a Venda: Restrição de integridade de dados.");
            }
            throw e;
        } catch (BusinessRuleException e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar a Venda. Violação de regra de negócio!");
        } catch (SQLException e) {
            throw new SQLException("Erro! Não foi possível deletar a Venda. Falha na conexão com o banco de dados!");
        }
    }

    /**
     * ===================== CANCELAR VENDA =====================
     */
    @Transactional
    public CancelamentoVendaResponseDTO cancelarVenda(Integer vendaId) {
        VendaModel venda = vendaRepository.findById(vendaId)
                .orElseThrow(() -> new ObjectNotFoundException("Venda não encontrada."));

        // ✅ Verifica se a venda pode ser cancelada
        if (venda.getStatus() != StatusVenda.FINALIZADA &&
                venda.getStatus() != StatusVenda.PENDENTE) {
            throw new BusinessRuleException("Venda não pode ser cancelada no status atual: " + venda.getStatus());
        }

        LocalDate dataVenda = venda.getDataVenda();
        long dias = ChronoUnit.DAYS.between(dataVenda, LocalDate.now());

        if (dias > 7) {
            throw new IllegalArgumentException("A venda só pode ser cancelada até 7 dias após a data da venda.");
        }

        // ✅ Atualiza status para CANCELADA e zera comissão
        venda.setStatus(StatusVenda.CANCELADA);
        venda.setValorComissao(0.0);
        vendaRepository.save(venda);

        // Restaura status do carro para "Disponível"
        StatusCarroModel disponivel = statusCarroRepository.findByNome("Disponível")
                .orElseThrow(() -> new ObjectNotFoundException("Status 'Disponível' não encontrado."));

        CarroModel carro = venda.getCarro();
        carro.setStatus(disponivel);
        carroRepository.save(carro);

        return new CancelamentoVendaResponseDTO(
                "Venda cancelada com sucesso.",
                carro.getId(),
                "Disponível"
        );
    }

    /**
     * ===================== RELATÓRIO DE COMISSÕES =====================
     */
    @Transactional(readOnly = true)
    public List<ComissaoVendedorDTO> relatorioComissoes(LocalDate inicio, LocalDate fim) {
        if (fim == null) {
            fim = LocalDate.now(); // regra de negócio: dataFim default = hoje
        }

        // Validação básica das datas
        if (inicio == null) {
            throw new IllegalArgumentException("Data de início é obrigatória");
        }

        if (inicio.isAfter(fim)) {
            throw new IllegalArgumentException("Data de início não pode ser após a data fim");
        }

        return vendaRepository.calcularComissoesPorPeriodo(inicio, fim);
    }
}