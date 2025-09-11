package br.com.usacar.vendas.model;

import br.com.usacar.vendas.rest.dto.ClienteDTO;
import br.com.usacar.vendas.rest.dto.PerfilDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "perfil" )
public class PerfilModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 50)
    private String nome; // Ex: ADMIN, VENDEDOR, CLIENTE

    private String descricao;

    @OneToMany(mappedBy = "perfil")
    private List<UsuarioModel> usuarios;

    public PerfilDTO toDTO(){
        ModelMapper modelMapper = new ModelMapper();
        return modelMapper.map(this, PerfilDTO.class);
    }
}

