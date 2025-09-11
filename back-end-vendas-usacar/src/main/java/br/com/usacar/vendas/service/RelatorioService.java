package br.com.usacar.vendas.service;

import br.com.usacar.vendas.repository.RelatorioRepository;
import br.com.usacar.vendas.rest.dto.RankingMarcaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RelatorioService {

    @Autowired
    private RelatorioRepository relatorioRepository;

    public List<RankingMarcaDTO> rankingMarcas(LocalDate dataInicio, LocalDate dataFim) {
        return relatorioRepository.rankingMarcas(dataInicio, dataFim);
    }
}
