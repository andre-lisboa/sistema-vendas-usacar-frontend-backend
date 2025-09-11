package br.com.usacar.vendas.service;

import br.com.usacar.vendas.rest.dto.HistoricoStatusCarroDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HistoricoStatusService {
    public List<HistoricoStatusCarroDTO> buscarPorCarro(Integer carroId) {
        // TODO: aqui você busca do banco, por enquanto devolvemos vazio
        return new ArrayList<>();
    }
}