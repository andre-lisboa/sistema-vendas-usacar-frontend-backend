package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.rest.dto.*;
import br.com.usacar.vendas.service.VendaService;
import br.com.usacar.vendas.service.VendedorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Controlador responsável por gerenciar as operações relacionadas às vendas.
 */
@RestController
@RequestMapping("vendas")
public class VendaController {
    @Autowired
    private VendedorService vendedorService;

    @Autowired
    private VendaService vendaService;

    @PutMapping("/{id}/cancelar")
    public ResponseEntity<CancelamentoVendaResponseDTO> cancelarVenda(@PathVariable Integer id) {
        CancelamentoVendaResponseDTO response = vendaService.cancelarVenda(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VendaDTO> obterPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(vendaService.obterPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<VendaDTO>> obterTodos() {
        return ResponseEntity.ok(vendaService.obterTodos());
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<RelatorioVendasDTO>> gerarRelatorio(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {

        List<RelatorioVendasDTO> relatorio = vendedorService.gerarRelatorioVendas(inicio, fim);
        return ResponseEntity.ok(relatorio);
    }

    @GetMapping("/comissoes")
    public ResponseEntity<List<ComissaoVendedorDTO>> relatorioComissoes(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {

        List<ComissaoVendedorDTO> relatorio = vendaService.relatorioComissoes(dataInicio, dataFim);
        return ResponseEntity.ok(relatorio);
    }

    @PostMapping
    public ResponseEntity<VendaDTO> salvar(@Valid @RequestBody VendaModel novaVenda) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vendaService.salvar(novaVenda));
    }

    @PutMapping
    public ResponseEntity<VendaDTO> atualizar(@Valid @RequestBody VendaModel vendaExistente) {
        return ResponseEntity.ok(vendaService.atualizar(vendaExistente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        vendaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}