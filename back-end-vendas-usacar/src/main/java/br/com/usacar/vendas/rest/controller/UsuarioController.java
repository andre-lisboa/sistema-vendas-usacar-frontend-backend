package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.rest.dto.UsuarioRequestDTO;
import br.com.usacar.vendas.rest.dto.UsuarioResponseDTO;
import br.com.usacar.vendas.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService; // ✅ Spring injeta automaticamente


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponseDTO cadastrarUsuario(@Valid @RequestBody UsuarioRequestDTO dto) {
        return usuarioService.cadastrarUsuario(dto);
    }
}

