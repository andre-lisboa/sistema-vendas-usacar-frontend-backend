package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.model.MarcaModel;
import br.com.usacar.vendas.rest.dto.MarcaDTO;
import br.com.usacar.vendas.service.MarcaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador responsável por gerenciar as operações relacionadas às marcas.
 */

@RestController
@RequestMapping("marca")
public class MarcaController {
    @Autowired
    private MarcaService marcaService;

    /**
     * Obtém uma marca pelo ID.
     * Link: http://localhost:8080/api/marca/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<MarcaDTO> obterPorId(@PathVariable Integer id) {
        MarcaDTO marcaDTO = marcaService.obterPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(marcaDTO);
    }

    /**
     * Obtém a lista de todas as marcas cadastradas.
     * Link: http://localhost:8080/api/marca
     */
    @GetMapping
    public ResponseEntity<List<MarcaDTO>> obterTodos() {
        List<MarcaDTO> marcaDTOList = marcaService.obterTodos();
        return ResponseEntity.ok(marcaDTOList);
    }

    /**
     * Salva uma nova marca na base de dados.
     * Link: http://localhost:8080/api/marca
     */
    @PostMapping
    public ResponseEntity<MarcaDTO> salvar(@Valid @RequestBody MarcaModel novaMarca) {
        MarcaDTO novaMarcaDTO = marcaService.salvar(novaMarca);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaMarcaDTO);
    }

    /**
     * Atualiza os dados de uma marca existente.
     * Link: http://localhost:8080/api/marca
     */
    @PutMapping
    public ResponseEntity<MarcaDTO> atualizar(@Valid @RequestBody MarcaModel marcaExistente) {
        MarcaDTO marcaAtualizadaDTO = marcaService.atualizar(marcaExistente);
        return ResponseEntity.status(HttpStatus.OK).body(marcaAtualizadaDTO);
    }

    /**
     * Deleta uma marca da base de dados.
     * Link: http://localhost:8080/api/marca
     */
    @DeleteMapping
    public void deletar(@Valid @RequestBody MarcaModel marcaExistente) {
        marcaService.deletar(marcaExistente);
    }
}
