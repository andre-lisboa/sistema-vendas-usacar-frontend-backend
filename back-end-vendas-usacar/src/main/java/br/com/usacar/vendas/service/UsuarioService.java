package br.com.usacar.vendas.service;


import br.com.usacar.vendas.model.PerfilModel;
import br.com.usacar.vendas.model.UsuarioModel;
import br.com.usacar.vendas.repository.PerfilRepository;
import br.com.usacar.vendas.repository.UsuarioRepository;
import br.com.usacar.vendas.rest.dto.UsuarioRequestDTO;
import br.com.usacar.vendas.rest.dto.UsuarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PerfilService perfilService; // usar o serviço de perfil
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByCpf(dto.getCpf())) {
            throw new RuntimeException("Já existe um usuário com esse CPF");
        }

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Já existe um usuário com esse Email");
        }

        PerfilModel perfil = perfilService.buscarPerfilEntityPorId(dto.getPerfilId());

        UsuarioModel usuario = new UsuarioModel();
        usuario.setNome(dto.getNome());
        usuario.setCpf(dto.getCpf());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(perfil);

        UsuarioModel salvo = usuarioRepository.save(usuario);

        return new UsuarioResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getCpf(),
                salvo.getEmail(),
                salvo.getPerfil().getNome()
        );
    }
}