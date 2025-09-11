package br.com.usacar.vendas.rest.controller;

import br.com.usacar.vendas.model.StatusCarroModel;
import br.com.usacar.vendas.rest.dto.StatusCarroDTO;
import br.com.usacar.vendas.service.StatusCarroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador responsável por gerenciar as operações relacionadas ao StatusCarro.
 */

@RestController
@RequestMapping("statuscarro")
public class StatusCarroController {
    @Autowired
    private StatusCarroService statusCarroService;

    @GetMapping("/{id}")
    public ResponseEntity<StatusCarroDTO> obterPorId(@PathVariable Integer id) {
        StatusCarroDTO dto = statusCarroService.obterPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<StatusCarroDTO>> obterTodos() {
        List<StatusCarroDTO> lista = statusCarroService.obterTodos();
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<StatusCarroDTO> salvar(@Valid @RequestBody StatusCarroModel novoStatusCarro) {
        StatusCarroDTO dto = statusCarroService.salvar(novoStatusCarro);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping
    public ResponseEntity<StatusCarroDTO> atualizar(@Valid @RequestBody StatusCarroModel statusCarroExistente) {
        StatusCarroDTO dto = statusCarroService.atualizar(statusCarroExistente);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @DeleteMapping
    public void deletar(@Valid @RequestBody StatusCarroModel statusCarroExistente) {
        statusCarroService.deletar(statusCarroExistente);
    }
}