package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.rest.dto.PerfilDTO;

import br.com.usacar.vendas.service.PerfilService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("perfil")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PerfilController {

    private final PerfilService perfilService; // injetando service

    // ✅ Listar todos os perfis
    @GetMapping
    public List<PerfilDTO> listarTodos() {
        return perfilService.listarTodosPerfis();
    }

    // ✅ Buscar por ID
    @GetMapping("/{id}")
    public PerfilDTO buscarPorId(@PathVariable Integer id) {
        return perfilService.buscarPerfilPorId(id);
    }

    // ✅ Buscar por nome
    @GetMapping("/nome/{nome}")
    public PerfilDTO buscarPorNome(@PathVariable String nome) {
        return perfilService.buscarPerfilPorNome(nome);
    }

    // ✅ Criar
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PerfilDTO criarPerfil(@RequestBody PerfilDTO perfilDTO) {
        return perfilService.criarPerfil(perfilDTO);
    }

    // ✅ Atualizar
    @PutMapping("/{id}")
    public PerfilDTO atualizarPerfil(@PathVariable Integer id, @RequestBody PerfilDTO perfilDTO) {
        return perfilService.atualizarPerfil(id, perfilDTO);
    }

    // ✅ Deletar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarPerfil(@PathVariable Integer id) {
        perfilService.deletarPerfil(id);
    }
}