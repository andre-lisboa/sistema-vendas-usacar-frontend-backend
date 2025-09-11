package br.com.usacar.vendas.service;

import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.repository.VendaRepository;

import br.com.usacar.vendas.rest.dto.RelatorioVendasDTO;
import br.com.usacar.vendas.rest.dto.VendaDetalheDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RelatorioVendaService {
    @Autowired
    private VendaRepository vendaRepository;

    public List<RelatorioVendasDTO> gerarRelatorio(LocalDate dataInicio, LocalDate dataFim) {
        List<VendaModel> vendas = vendaRepository.findVendasFinalizadasPorPeriodo(dataInicio, dataFim);

        if (vendas.isEmpty()) return Collections.emptyList();

        return vendas.stream()
                .collect(Collectors.groupingBy(VendaModel::getVendedor))
                .entrySet()
                .stream()
                .map(entry -> {
                    var vendedor = entry.getKey();
                    var listaVendas = entry.getValue();

                    List<VendaDetalheDTO> detalhes = listaVendas.stream().map(v -> {
                        VendaDetalheDTO d = new VendaDetalheDTO();
                        d.setId(v.getId());
                        d.setData(v.getDataVenda()); // já é LocalDate no seu VendaModel
                        d.setCliente(v.getCliente().getNome());
                        d.setVeiculo(v.getCarro().getModelo().getNome());
                        d.setValor(v.getValorVenda());
                        return d;
                    }).toList();

                    return new RelatorioVendasDTO(
                            vendedor.getNome(),
                            vendedor.getCpf(),
                            (long) listaVendas.size(),
                            listaVendas.stream()
                                    .map(v -> BigDecimal.valueOf(v.getValorVenda()))
                                    .reduce(BigDecimal.ZERO, BigDecimal::add),
                            detalhes
                    );
                })
                .collect(Collectors.toList());
    }
}