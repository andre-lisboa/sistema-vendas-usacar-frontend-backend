package br.com.usacar.vendas.rest.dto;

import br.com.usacar.vendas.model.StatusVenda; // ✅ Import do ENUM
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

@Data
public class VendaDTO {
    private Integer id;
    private LocalDate dataVenda; // ✅ Mudar de Date para LocalDate
    private double valorVenda;
    private double valorComissao;
    private Integer carroID;
    private Integer clienteID;
    private Integer vendedorID;
    private StatusVenda status; // ✅ Usar ENUM aqui também
}
