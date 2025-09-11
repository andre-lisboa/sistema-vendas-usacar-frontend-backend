package br.com.usacar.vendas.service;


import java.math.BigDecimal;
import br.com.usacar.vendas.exception.*;
import br.com.usacar.vendas.model.VendaModel;
import br.com.usacar.vendas.model.VendedorModel;
import br.com.usacar.vendas.repository.VendaRepository;
import br.com.usacar.vendas.repository.VendedorRepository;
import br.com.usacar.vendas.rest.dto.RelatorioVendasDTO;
import br.com.usacar.vendas.rest.dto.VendedorRequestDTO;
import org.springframework.dao.DataIntegrityViolationException;
import br.com.usacar.vendas.rest.dto.VendaDetalheDTO;
import br.com.usacar.vendas.rest.dto.VendedorDTO;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço responsável pelas operações de negócio relacionadas ao Vendedor.
 */

@Service
public class VendedorService {

    @Autowired
    private VendedorRepository vendedorRepository;

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;


    @Transactional(readOnly = true)
    public VendedorDTO obterPorId(Integer id) {
        VendedorModel vendedor = vendedorRepository.findById(id)
                .orElseThrow(() -> new ObjectNotFoundException("Vendedor com ID " + id + " não encontrado."));
        return vendedor.toDTO();
    }

    @Transactional(readOnly = true)
    public List<VendedorDTO> obterTodos() {
        List<VendedorModel> vendedores = vendedorRepository.findAll();
        return vendedores.stream()
                .map(VendedorModel::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public VendedorDTO salvar(VendedorModel novoVendedor) {
        try {
            if (vendedorRepository.existsByCpf(novoVendedor.getCpf())) {
                throw new ConstraintException("Já existe um Vendedor com esse CPF " + novoVendedor.getCpf() + " na base de dados!");
            }
            return vendedorRepository.save(novoVendedor).toDTO();
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityException("Erro! Não foi possível salvar o Vendedor " + novoVendedor.getNome() + "!");
        } catch (Exception e) {
            throw new BusinessRuleException("Erro! Não foi possível salvar o Vendedor " + novoVendedor.getNome() + ".");
        }
    }

    @Transactional
    public VendedorDTO atualizar(VendedorModel vendedorExistente) {
        try {
            if (!vendedorRepository.existsById(vendedorExistente.getId())) {
                throw new ObjectNotFoundException("O Vendedor com ID " + vendedorExistente.getId() + " não existe na base de dados!");
            }
            return vendedorRepository.save(vendedorExistente).toDTO();
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityException("Erro! Não foi possível atualizar o Vendedor " + vendedorExistente.getNome() + "!");
        } catch (Exception e) {
            throw new BusinessRuleException("Erro! Não foi possível atualizar o Vendedor " + vendedorExistente.getNome() + ".");
        }
    }

    @Transactional
    public void deletar(Integer id) {
        try {
            VendedorModel vendedorExistente = vendedorRepository.findById(id)
                    .orElseThrow(() -> new ObjectNotFoundException("Vendedor inexistente na base de dados!"));

            vendedorRepository.delete(vendedorExistente);
        } catch (DataIntegrityViolationException e) {
            throw new DataIntegrityException("Erro! Não foi possível deletar o Vendedor!");
        } catch (Exception e) {
            throw new BusinessRuleException("Erro! Não foi possível deletar o Vendedor.");
        }
    }

    public List<RelatorioVendasDTO> gerarRelatorioVendas(LocalDate dataInicio, LocalDate dataFim) {
        List<VendaModel> vendas = vendaRepository.findByDataVendaBetweenAndStatus(dataInicio, dataFim, "FINALIZADA");

        return vendas.stream()
                .collect(Collectors.groupingBy(VendaModel::getVendedor))
                .entrySet().stream()
                .map(entry -> {
                    VendedorModel vendedor = entry.getKey();
                    List<VendaModel> vendasDoVendedor = entry.getValue();

                    List<VendaDetalheDTO> detalhes = vendasDoVendedor.stream()
                            .map(v -> {
                                VendaDetalheDTO dto = new VendaDetalheDTO();
                                dto.setId(v.getId());
                                dto.setData(v.getDataVenda());
                                dto.setCliente(v.getCliente().getNome());
                                dto.setVeiculo(v.getCarro().getModelo().getNome());
                                dto.setValor(v.getValorVenda());
                                return dto;
                            }).collect(Collectors.toList());

                    BigDecimal total = vendasDoVendedor.stream()
                            .map(v -> BigDecimal.valueOf(v.getValorVenda()))
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    return new RelatorioVendasDTO(
                            vendedor.getNome(),
                            vendedor.getCpf(),
                            (long) vendasDoVendedor.size(),
                            total,
                            detalhes
                    );
                }).collect(Collectors.toList());
    }

    //METODO CRIPRITROGRAFAR
    public Integer cadastrar(VendedorRequestDTO dto) {
        if (vendedorRepository.existsByCpf(dto.getCpf())) {
            throw new BusinessRuleException("CPF já cadastrado.");
        }
        if (vendedorRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessRuleException("E-mail já está em uso.");
        }

        VendedorModel vendedor = new VendedorModel();
        vendedor.setNome(dto.getNome());
        vendedor.setCpf(dto.getCpf());
        vendedor.setTelefone(dto.getTelefone());
        vendedor.setEmail(dto.getEmail());
        vendedor.setDataAdmissao(dto.getDataAdmissao());
        vendedor.setSenha(passwordEncoder.encode(dto.getSenha()));

        return vendedorRepository.save(vendedor).getId();
    }
}