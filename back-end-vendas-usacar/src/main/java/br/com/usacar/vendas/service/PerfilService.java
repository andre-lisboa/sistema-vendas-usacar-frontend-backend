package br.com.usacar.vendas.service;

import br.com.usacar.vendas.model.PerfilModel;
import br.com.usacar.vendas.repository.PerfilRepository;
import br.com.usacar.vendas.rest.dto.PerfilDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class PerfilService {
    private final PerfilRepository perfilRepository;
    private final ModelMapper modelMapper;

    // ✅ CORRIGIDO: Nome do método
    public List<PerfilDTO> listarTodosPerfis() {
        return perfilRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PerfilDTO buscarPerfilPorId(Integer id) {
        PerfilModel perfil = perfilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil não encontrado"));
        return toDTO(perfil);
    }

    public PerfilDTO buscarPerfilPorNome(String nome) {
        PerfilModel perfil = perfilRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Perfil não encontrado"));
        return toDTO(perfil);
    }

    public PerfilDTO criarPerfil(PerfilDTO perfilDTO) {
        if (perfilRepository.findByNome(perfilDTO.getNome()).isPresent()) {
            throw new RuntimeException("Já existe um perfil com este nome");
        }

        PerfilModel perfil = toEntity(perfilDTO);
        perfil = perfilRepository.save(perfil);
        return toDTO(perfil);
    }

    public PerfilDTO atualizarPerfil(Integer id, PerfilDTO perfilDTO) {
        PerfilModel perfilExistente = perfilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil não encontrado"));

        if (!perfilExistente.getNome().equals(perfilDTO.getNome()) &&
                perfilRepository.findByNome(perfilDTO.getNome()).isPresent()) {
            throw new RuntimeException("Já existe um perfil com este nome");
        }

        perfilExistente.setNome(perfilDTO.getNome());
        perfilExistente.setDescricao(perfilDTO.getDescricao());

        PerfilModel perfilAtualizado = perfilRepository.save(perfilExistente);
        return toDTO(perfilAtualizado);
    }

    public void deletarPerfil(Integer id) {
        // ✅ CORRIGIDO: Verificação simplificada
        if (perfilRepository.existsById(id)) {
            // Verifica se há usuários associados (implemente esta lógica se necessário)
            // if (!perfilRepository.findUsuariosByPerfilId(id).isEmpty()) {
            //     throw new RuntimeException("Não é possível excluir o perfil pois existem usuários associados");
            // }
            perfilRepository.deleteById(id);
        } else {
            throw new RuntimeException("Perfil não encontrado");
        }
    }

    // Método para o UsuarioService
    public PerfilModel buscarPerfilEntityPorId(Integer id) {
        return perfilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil não encontrado com ID: " + id));
    }

    private PerfilDTO toDTO(PerfilModel perfil) {
        return modelMapper.map(perfil, PerfilDTO.class);
    }

    private PerfilModel toEntity(PerfilDTO perfilDTO) {
        return modelMapper.map(perfilDTO, PerfilModel.class);
    }
}

