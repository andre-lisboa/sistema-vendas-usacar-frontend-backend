package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.model.CarroModel;
import br.com.usacar.vendas.rest.dto.*;
import br.com.usacar.vendas.service.CarroService;
import br.com.usacar.vendas.service.HistoricoStatusService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador responsável por gerenciar as operações relacionadas aos carros.
 */

@RestController
@RequestMapping("carros")
public class CarroController {
    @Autowired
    private CarroService carroService;

    @Autowired
    private HistoricoStatusService historicoStatusService;

    // Listar todos os carros
    @GetMapping
    public ResponseEntity<List<CarroDTO>> listarTodos() {
        return ResponseEntity.ok(carroService.obterTodos());
    }

    // Obter carro por ID
    @GetMapping("/{id}")
    public ResponseEntity<CarroDTO> obterPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(carroService.obterPorId(id));
    }

    // Salvar novo carro
    @PostMapping
    public ResponseEntity<CarroDTO> salvar(@Valid @RequestBody CarroModel novoCarro) {
        return ResponseEntity.ok(carroService.salvar(novoCarro));
    }

    // Atualizar carro existente
    @PutMapping("/{id}")
    public ResponseEntity<CarroDTO> atualizar(@PathVariable Integer id,
                                              @Valid @RequestBody CarroModel carroAtualizado) {
        carroAtualizado.setId(id);
        return ResponseEntity.ok(carroService.atualizar(carroAtualizado));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<AtualizarStatusResponseDTO> atualizarStatus(
            @PathVariable Integer id,
            @RequestBody AtualizarStatusRequestDTO request) {

        return ResponseEntity.ok(carroService.atualizarStatus(id, request.getNovoStatus()));
    }

    // Deletar carro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        CarroModel carroModel = new CarroModel();
        carroModel.setId(id);
        carroService.deletar(carroModel);
        return ResponseEntity.noContent().build();
    }

    // Alterar status do carro
    @PostMapping("/{id}/status")
    public ResponseEntity<HistoricoStatusCarroDTO> alterarStatus(
            @PathVariable Integer id,
            @Valid @RequestBody AlteracaoStatusRequestDTO request
    ) {
        HistoricoStatusCarroDTO historicoDTO =
                carroService.alterarStatus(id, request.getNovoStatusId(), request.getUsuarioResponsavel());
        return ResponseEntity.ok(historicoDTO);
    }

    // Histórico Status Carro - GET /carros/{id}/historico-status
    @GetMapping("/{id}/historico-status")
    public ResponseEntity<List<HistoricoStatusCarroDTO>> listarHistoricoStatus(@PathVariable Integer id) {
        List<HistoricoStatusCarroDTO> historico = carroService.obterHistoricoStatus(id);
        if (historico == null || historico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(historico);
    }
    @GetMapping("/estoque")
    public ResponseEntity<List<CarroEstoqueDTO>> consultarEstoque(
            @RequestParam(required = false) String marca,
            @RequestParam(required = false) String modelo,
            @RequestParam(required = false) Integer anoFabricacao,
            @RequestParam(required = false) String cor,
            @RequestParam(required = false) Integer kmMaxima,
            @RequestParam(required = false) String status) {

        return ResponseEntity.ok(
                carroService.consultarEstoque(marca, modelo, anoFabricacao, cor, kmMaxima, status)
        );
    }
}
