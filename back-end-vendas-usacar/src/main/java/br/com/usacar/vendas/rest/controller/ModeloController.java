package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.model.ModeloModel;
import br.com.usacar.vendas.rest.dto.ModeloDTO;
import br.com.usacar.vendas.service.ModeloService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador responsável por gerenciar as operações relacionadas aos modelos.
 */

@RestController
@RequestMapping("modelo")
public class ModeloController {
    @Autowired
    private ModeloService modeloService;

    /**
     * Obtém um modelo pelo ID.
     * Link: http://localhost:8080/api/modelo/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ModeloDTO> obterPorId(@PathVariable Integer id) {
        ModeloDTO modeloDTO = modeloService.obterPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(modeloDTO);
    }

    /**
     * Obtém a lista de todos os modelos cadastrados.
     * Link: http://localhost:8080/api/modelo
     */
    @GetMapping
    public ResponseEntity<List<ModeloDTO>> obterTodos() {
        List<ModeloDTO> modeloDTOList = modeloService.obterTodos();
        return ResponseEntity.ok(modeloDTOList);
    }

    /**
     * Salva um novo modelo na base de dados.
     * Link: http://localhost:8080/api/modelo
     */
    @PostMapping
    public ResponseEntity<ModeloDTO> salvar(@Valid @RequestBody ModeloModel novoModelo) {
        ModeloDTO novoModeloDTO = modeloService.salvar(novoModelo);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoModeloDTO);
    }

    /**
     * Atualiza os dados de um modelo existente.
     * Link: http://localhost:8080/api/modelo
     */
    @PutMapping
    public ResponseEntity<ModeloDTO> atualizar(@Valid @RequestBody ModeloModel modeloExistente) {
        ModeloDTO modeloAtualizadoDTO = modeloService.atualizar(modeloExistente);
        return ResponseEntity.status(HttpStatus.OK).body(modeloAtualizadoDTO);
    }

    /**
     * Deleta um modelo da base de dados.
     * Link: http://localhost:8080/api/modelo
     */
    @DeleteMapping
    public void deletar(@Valid @RequestBody ModeloModel modeloExistente) {
        modeloService.deletar(modeloExistente);
    }
}
