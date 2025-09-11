package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.model.CorModel;
import br.com.usacar.vendas.rest.dto.CorDTO;
import br.com.usacar.vendas.service.CorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("cor")
public class CorController {
    @Autowired
    private CorService corService;

    /**
     * Obtém uma cor pelo ID.
     * Link: http://localhost:8080/api/cor/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<CorDTO> obterPorId(@PathVariable Integer id) {
        CorDTO corDTO = corService.obterPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(corDTO);
    }

    /**
     * Obtém a lista de todas as cores cadastradas.
     * Link: http://localhost:8080/api/cor
     */
    @GetMapping
    public ResponseEntity<List<CorDTO>> obterTodos() {
        List<CorDTO> corDTOList = corService.obterTodos();
        return ResponseEntity.ok(corDTOList);
    }

    /**
     * Salva uma nova cor na base de dados.
     * Link: http://localhost:8080/api/cor
     */
    @PostMapping
    public ResponseEntity<CorDTO> salvar(@Valid @RequestBody CorModel novaCor) {
        CorDTO novaCorDTO = corService.salvar(novaCor);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaCorDTO);
    }

    /**
     * Atualiza os dados de uma cor existente.
     * Link: http://localhost:8080/api/cor
     */
    @PutMapping
    public ResponseEntity<CorDTO> atualizar(@Valid @RequestBody CorModel corExistente) {
        CorDTO corAtualizadaDTO = corService.atualizar(corExistente);
        return ResponseEntity.status(HttpStatus.OK).body(corAtualizadaDTO);
    }

    /**
     * Deleta uma cor da base de dados.
     * Link: http://localhost:8080/api/cor
     */
    @DeleteMapping
    public void deletar(@Valid @RequestBody CorModel corExistente) {
        corService.deletar(corExistente);
    }
}
