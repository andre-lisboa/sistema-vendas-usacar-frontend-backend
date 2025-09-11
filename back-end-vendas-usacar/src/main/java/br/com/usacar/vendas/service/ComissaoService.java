package br.com.usacar.vendas.service;


import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.repository.ComissaoRepository;
import br.com.usacar.vendas.repository.VendaRepository;
import br.com.usacar.vendas.rest.dto.ComissaoDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComissaoService {
    private final VendaRepository vendaRepository;

    public ComissaoService(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public List<ComissaoDTO> reajustarComissoes(LocalDate inicio, LocalDate fim,
                                                double valorMinimo, double percentualReajuste,
                                                boolean simulacao) {

        // Buscar vendas no período (direto com LocalDate)
        List<VendaModel> vendas = vendaRepository.findByDataVendaBetween(inicio, fim);

        return vendas.stream()
                .filter(v -> v.getValorVenda() >= valorMinimo)
                .map(v -> {
                    double comissaoAnterior = v.getValorComissao();
                    double comissaoReajustada = comissaoAnterior + (comissaoAnterior * percentualReajuste / 100);

                    if (!simulacao) {
                        v.setValorComissao(comissaoReajustada);
                        vendaRepository.save(v);
                    }

                    ComissaoDTO dto = new ComissaoDTO();
                    dto.setVendedor(v.getVendedor().getNome());
                    dto.setValorTotalVendas(v.getValorVenda());
                    dto.setComissaoAnterior(comissaoAnterior);
                    dto.setComissaoReajustada(comissaoReajustada);
                    return dto;
                })
                .collect(Collectors.toList());
    }
}