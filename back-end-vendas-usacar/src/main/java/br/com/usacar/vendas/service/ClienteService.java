package br.com.usacar.vendas.service;



import br.com.usacar.vendas.exception.ConstraintException;
import br.com.usacar.vendas.exception.ObjectNotFoundException;
import br.com.usacar.vendas.model.ClienteModel;
import br.com.usacar.vendas.repository.ClienteRepository;
import br.com.usacar.vendas.rest.dto.ClienteDTO;
import br.com.usacar.vendas.rest.dto.HistoricoVendaDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    //MÉTODO HISTORICO DE VENDA
    public List<HistoricoVendaDTO> historicoVendas(Integer clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new ObjectNotFoundException("Cliente não encontrado!");
        }
        return clienteRepository.buscarHistoricoVendas(clienteId);
    }

    @Transactional(readOnly = true)
    public ClienteDTO obterPorId(Integer id) {
        ClienteModel cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Cliente com ID " + id + " não encontrado."));
        return cliente.toDTO();
    }

    @Transactional(readOnly = true)
    public ClienteDTO obterPorCpf(String cpf) {
        ClienteModel cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new ObjectNotFoundException("Cliente com CPF " + cpf + " não encontrado."));
        return cliente.toDTO();
    }

    @Transactional(readOnly = true)
    public boolean existePorCpf(String cpf) {
        return clienteRepository.existsByCpf(cpf);
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> obterTodos() {
        return clienteRepository.findAll().stream()
                .map(ClienteModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public ClienteDTO salvar(ClienteModel novoCliente) {
        validateUniquenessForNewClient(novoCliente);
        return clienteRepository.save(novoCliente).toDTO();
    }

    @Transactional
    public ClienteDTO atualizar(ClienteModel clienteExistente) {
        if (!clienteRepository.existsById(clienteExistente.getId())) {
            throw new ObjectNotFoundException("Cliente com ID " + clienteExistente.getId() + " não encontrado.");
        }

        validateUniquenessForExistingClient(clienteExistente);
        return clienteRepository.save(clienteExistente).toDTO();
    }

    @Transactional
    public void deletar(Integer id) {
        if (!clienteRepository.existsById(id)) {
            throw new ObjectNotFoundException("Cliente com ID " + id + " não encontrado.");
        }

        clienteRepository.deleteById(id);
    }

    private void validateUniquenessForNewClient(ClienteModel cliente) {
        if (clienteRepository.existsByCpf(cliente.getCpf())) {
            throw new ConstraintException("Já existe um Cliente com esse CPF: " + cliente.getCpf());
        }
        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new ConstraintException("Já existe um Cliente com esse e-mail: " + cliente.getEmail());
        }
        if (clienteRepository.existsByTelefone(cliente.getTelefone())) {
            throw new ConstraintException("Já existe um Cliente com esse telefone: " + cliente.getTelefone());
        }
    }

    private void validateUniquenessForExistingClient(ClienteModel cliente) {
        // ✅ CORRIGIDO: Uso de .equals() para comparação de Integers
        Optional<ClienteModel> clienteComCpf = clienteRepository.findByCpf(cliente.getCpf());
        if (clienteComCpf.isPresent() && !Objects.equals(clienteComCpf.get().getId(), cliente.getId())) {
            throw new ConstraintException("CPF já utilizado por outro cliente: " + cliente.getCpf());
        }

        Optional<ClienteModel> clienteComEmail = clienteRepository.findByEmail(cliente.getEmail());
        if (clienteComEmail.isPresent() && !Objects.equals(clienteComEmail.get().getId(), cliente.getId())) {
            throw new ConstraintException("E-mail já utilizado por outro cliente: " + cliente.getEmail());
        }

        Optional<ClienteModel> clienteComTelefone = clienteRepository.findByTelefone(cliente.getTelefone());
        if (clienteComTelefone.isPresent() && !Objects.equals(clienteComTelefone.get().getId(), cliente.getId())) {
            throw new ConstraintException("Telefone já utilizado por outro cliente: " + cliente.getTelefone());
        }
    }
}