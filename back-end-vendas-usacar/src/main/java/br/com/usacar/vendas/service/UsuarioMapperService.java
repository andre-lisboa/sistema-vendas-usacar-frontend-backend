package br.com.usacar.vendas.service;

import br.com.usacar.vendas.model.UsuarioModel;
import br.com.usacar.vendas.rest.dto.UsuarioDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class UsuarioMapperService {
    private final ModelMapper modelMapper;

    public UsuarioMapperService(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public UsuarioDTO toDTO(UsuarioModel usuario) {
        return modelMapper.map(usuario, UsuarioDTO.class);
    }

    public UsuarioModel toEntity(UsuarioDTO dto) {
        return modelMapper.map(dto, UsuarioModel.class);
    }
}
