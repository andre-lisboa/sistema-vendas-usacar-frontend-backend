package br.com.usacar.vendas.rest.controller;

import br.com.usacar.vendas.rest.dto.RankingMarcaDTO;
import br.com.usacar.vendas.rest.dto.RelatorioVendasDTO;
import br.com.usacar.vendas.service.RelatorioService;
import br.com.usacar.vendas.service.RelatorioVendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

import java.util.List;

@RestController
@RequestMapping("relatorios")
public class RelatorioController {

    @Autowired
    private RelatorioVendaService relatorioVendaService;

    @Autowired
    private RelatorioService relatorioService;

    @GetMapping("/vendas")
    public List<RelatorioVendasDTO> relatorioVendas(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataInicio,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate dataFim) {

        return relatorioVendaService.gerarRelatorio(dataInicio, dataFim);
    }

    @GetMapping("/marcas-mais-vendidas")
    public ResponseEntity<List<RankingMarcaDTO>> rankingMarcas(
            @RequestParam(required = false) LocalDate dataInicio,
            @RequestParam(required = false) LocalDate dataFim) {

        return ResponseEntity.ok(relatorioService.rankingMarcas(dataInicio, dataFim));
    }
}

