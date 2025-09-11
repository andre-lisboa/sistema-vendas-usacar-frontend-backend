package br.com.usacar.vendas.rest.controller;


import br.com.usacar.vendas.rest.dto.ComissaoDTO;
import br.com.usacar.vendas.rest.dto.ComissaoReajusteRequestDTO;
import br.com.usacar.vendas.service.ComissaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("comissoes")
public class ComissaoController {
    @Autowired
    private ComissaoService comissaoService;

    // Reajuste de comissão (já adequado ao seu front)
    @PostMapping("/reajustar")
    public List<ComissaoDTO> reajustarComissoes(@RequestBody ComissaoReajusteRequestDTO request) {
        return comissaoService.reajustarComissoes(
                request.getDataInicio(),
                request.getDataFim(),
                request.getValorMinimoTotalVendas(),
                request.getPercentualReajuste(),
                request.isSimulacao()
        );
    }
}