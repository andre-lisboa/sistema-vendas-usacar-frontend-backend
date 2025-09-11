package br.com.usacar.vendas.rest.controller;

import br.com.usacar.vendas.model.ClienteModel;
import br.com.usacar.vendas.rest.dto.ClienteDTO;
import br.com.usacar.vendas.rest.dto.HistoricoVendaDTO;
import br.com.usacar.vendas.service.ClienteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador responsável por gerenciar as operações relacionadas aos clientes.
 */

@RestController
@RequestMapping("cliente")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class ClienteController {

    /**
     * Instância do serviço de clientes, responsável por encapsular a lógica de negócios
     * e intermediar as operações entre o controlador e o repositório.
     */
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obterPorId(@PathVariable Integer id) {
        ClienteDTO clienteDTO = clienteService.obterPorId(id);
        return ResponseEntity.ok(clienteDTO);
    }

    @GetMapping("/por-cpf/{cpf}")
    public ResponseEntity<ClienteDTO> obterPorCpf(@PathVariable String cpf) {
        ClienteDTO clienteDTO = clienteService.obterPorCpf(cpf);
        return ResponseEntity.ok(clienteDTO);
    }

    @GetMapping("/existe-cpf/{cpf}")
    public ResponseEntity<Boolean> existePorCpf(@PathVariable String cpf) {
        boolean existe = clienteService.existePorCpf(cpf);
        return ResponseEntity.ok(existe);
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> obterTodos() {
        List<ClienteDTO> clienteDTOList = clienteService.obterTodos();
        return ResponseEntity.ok(clienteDTOList);
    }

    @GetMapping("/{id}/historico-vendas")
    public ResponseEntity<List<HistoricoVendaDTO>> historicoVendas(@PathVariable Integer id) {
        return ResponseEntity.ok(clienteService.historicoVendas(id));
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> salvar(@RequestBody ClienteModel novoCliente) {
        ClienteDTO novoClienteDTO = clienteService.salvar(novoCliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoClienteDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> atualizar(
            @PathVariable Integer id,
            @RequestBody ClienteModel clienteExistente) {

        // ✅ CORRIGIDO: Uso de .equals() para comparação de Integers
        if (!id.equals(clienteExistente.getId())) {
            throw new IllegalArgumentException("ID da URL não corresponde ao ID do objeto");
        }

        ClienteDTO clienteExistenteDTO = clienteService.atualizar(clienteExistente);
        return ResponseEntity.ok(clienteExistenteDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        clienteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}