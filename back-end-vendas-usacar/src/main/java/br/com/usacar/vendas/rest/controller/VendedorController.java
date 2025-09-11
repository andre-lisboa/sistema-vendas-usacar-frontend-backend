package br.com.usacar.vendas.rest.controller;

import br.com.usacar.vendas.model.VendedorModel;
import br.com.usacar.vendas.rest.dto.RelatorioVendasDTO;
import br.com.usacar.vendas.rest.dto.VendedorDTO;
import br.com.usacar.vendas.rest.dto.VendedorRequestDTO;
import br.com.usacar.vendas.service.VendedorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Controlador responsável por gerenciar as operações relacionadas aos vendedores.
 */
@RestController
@RequestMapping("vendedor")
public class VendedorController {
    @Autowired
    private VendedorService vendedorService;

    @GetMapping("/{id}")
    public ResponseEntity<VendedorDTO> obterPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(vendedorService.obterPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<VendedorDTO>> obterTodos() {
        return ResponseEntity.ok(vendedorService.obterTodos());
    }

    @PostMapping
    public ResponseEntity<VendedorDTO> salvar(@Valid @RequestBody VendedorModel novoVendedor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vendedorService.salvar(novoVendedor));
    }

    @PostMapping("/vendedor")
    public ResponseEntity<Map<String, Object>> cadastrar(@Valid @RequestBody VendedorRequestDTO dto) {
        Integer id = vendedorService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of("mensagem", "Vendedor cadastrado com sucesso.", "vendedorId", id)
        );
    }

    @PutMapping
    public ResponseEntity<VendedorDTO> atualizar(@Valid @RequestBody VendedorModel vendedorExistente) {
        return ResponseEntity.ok(vendedorService.atualizar(vendedorExistente));
    }

    // 🔥 Aqui estava o erro: agora passamos o ID, não o objeto inteiro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        vendedorService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // Relatório de vendas por vendedor
    @GetMapping("/relatorio")
    public ResponseEntity<List<RelatorioVendasDTO>> gerarRelatorio(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim) {
        return ResponseEntity.ok(vendedorService.gerarRelatorioVendas(inicio, fim));
    }
}