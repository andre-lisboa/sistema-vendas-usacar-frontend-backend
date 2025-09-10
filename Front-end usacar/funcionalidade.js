// =======================
// Configuração Endpoints
// =======================
// funcionalidade.js - Código completo atualizado

// URL base da API
// 🔗 URL base da API
// 🔗 URL base da API - COM /api no caminho
// ==============================
const apiUrl = "http://localhost:8080";

const Endpoints = {
  // Clientes
  clientes: `${apiUrl}/api/cliente`,
  clienteById: (id) => `${apiUrl}/api/cliente/${id}`,
  clientePorCpf: (cpf) => `${apiUrl}/api/cliente/por-cpf/${encodeURIComponent(cpf)}`,

  // Perfis
  listarPerfis: `${apiUrl}/api/perfil`,

  // Usuários
  cadastrarUsuario: `${apiUrl}/api/usuarios`,

  // Comissões
  reajustarComissoes: `${apiUrl}/api/comissoes/reajustar`,

  // Carros
  historicoCarro: (id) => `${apiUrl}/api/carros/${id}/historico-status`,
  atualizarStatusCarro: (id) => `${apiUrl}/api/carros/${id}/status`,
  estoque: `${apiUrl}/api/carros/estoque`,

  // Vendas
  cancelarVenda: (id) => `${apiUrl}/api/vendas/${id}/cancelar`,

  // Relatórios
  relatorioVendas: (dataInicio, dataFim) =>
    `${apiUrl}/api/relatorios/vendas?dataInicio=${encodeURIComponent(dataInicio)}&dataFim=${encodeURIComponent(dataFim)}`,
  rankingMarcas: (dataInicio, dataFim) => {
    const qs = [];
    if (dataInicio) qs.push(`dataInicio=${encodeURIComponent(dataInicio)}`);
    if (dataFim) qs.push(`dataFim=${encodeURIComponent(dataFim)}`);
    return `${apiUrl}/api/relatorios/marcas-mais-vendidas${qs.length ? "?" + qs.join("&") : ""}`;
  },

  // Vendedores (usa o endpoint que devolve { mensagem, vendedorId })
  cadastrarVendedor: `${apiUrl}/api/vendedor`
};

// ==============================
// Utilitários
// ==============================
const BRL = (v) =>
  (typeof v === "number" ? v : Number(v || 0))
    .toLocaleString("pt-BR", { style: "currency", currency: "BRL" });

const el = (id) => document.getElementById(id);

function showError(elementId, message) {
  const element = document.getElementById(elementId);
  if (element) {
    element.innerHTML = `<div class="alert alert-danger">${message}</div>`;
    setTimeout(() => { element.innerHTML = ''; }, 5000);
  }
}

function showSuccess(elementId, message) {
  const element = document.getElementById(elementId);
  if (element) {
    element.innerHTML = `<div class="alert alert-success">${message}</div>`;
    setTimeout(() => { element.innerHTML = ''; }, 5000);
  }
}

// ==============================
// CLIENTES - Gerenciamento Completo
// ==============================
const gerenciarClientes = (() => {
  // Formatar data para exibição
  const formatarData = (data) => {
    if (!data) return '';
    if (typeof data === 'string') {
      return data.split('T')[0];
    }
    return '';
  };

  // Limpar formulário
  const clearForm = () => {
    const form = el('clienteForm');
    if (form) {
      form.reset();
      const hiddenId = el('clienteId');
      if (hiddenId) hiddenId.value = '';
      
      const dataCadastro = el('dataCadastro');
      if (dataCadastro && !dataCadastro.value) {
        const hoje = new Date().toISOString().split('T')[0];
        dataCadastro.value = hoje;
      }
    }
  };

  // Preencher formulário para edição
  const editCliente = (id) => {
    fetch(Endpoints.clienteById(id))
      .then(res => {
        if (!res.ok) throw new Error('Cliente não encontrado');
        return res.json();
      })
      .then(cliente => {
        el('clienteId').value = cliente.id;
        el('clienteNome').value = cliente.nome;
        el('clienteCpf').value = cliente.cpf;
        el('clienteTelefone').value = cliente.telefone;
        el('clienteEmail').value = cliente.email;
        el('dataCadastro').value = formatarData(cliente.dataCadastro);
      })
      .catch(error => {
        showError('clienteMensagem', 'Erro ao carregar cliente: ' + error.message);
      });
  };

  // Deletar cliente
  const deleteCliente = (id, nome) => {
    if (confirm(`Tem certeza que deseja excluir o cliente ${nome}?`)) {
      fetch(Endpoints.clienteById(id), {
        method: 'DELETE',
        headers: { 'Content-Type': 'application/json' }
      })
      .then(res => {
        if (!res.ok) throw new Error('Erro ao excluir cliente');
        return res.text();
      })
      .then(() => {
        showSuccess('clienteMensagem', 'Cliente excluído com sucesso!');
        fetchClientes();
      })
      .catch(error => {
        showError('clienteMensagem', 'Erro ao excluir cliente: ' + error.message);
      });
    }
  };

  // Salvar cliente (POST ou PUT)
  const setupClienteForm = () => {
    const form = el('clienteForm');
    if (!form) return;

    form.addEventListener('submit', function (e) {
      e.preventDefault();

      const id = el('clienteId').value;
      const cliente = {
        nome: el('clienteNome').value,
        cpf: el('clienteCpf').value.replace(/\D/g, ''),
        telefone: el('clienteTelefone').value.replace(/\D/g, ''),
        email: el('clienteEmail').value,
        dataCadastro: el('dataCadastro').value
      };

      if (id) cliente.id = parseInt(id);

      const method = id ? 'PUT' : 'POST';
      const url = id ? Endpoints.clienteById(id) : Endpoints.clientes;

      fetch(url, {
        method: method,
        headers: { 
          'Content-Type': 'application/json',
          'Accept': 'application/json'
        },
        body: JSON.stringify(cliente)
      })
      .then(async res => {
        const data = await res.json().catch(() => ({}));
        if (!res.ok) throw new Error(data.message || `Erro ${res.status}: ${res.statusText}`);
        return data;
      })
      .then(() => {
        showSuccess('clienteMensagem', id ? 'Cliente atualizado com sucesso!' : 'Cliente cadastrado com sucesso!');
        clearForm();
        fetchClientes();
      })
      .catch(error => {
        showError('clienteMensagem', 'Erro ao salvar cliente: ' + error.message);
      });
    });
  };

  // Buscar cliente por CPF (usando o endpoint dedicado)
  const setupPesquisaCliente = () => {
    const btnPesquisar = el('btnPesquisarCliente');
    if (!btnPesquisar) return;

    btnPesquisar.addEventListener('click', async function () {
      const cpfPesquisa = el('clienteCpf').value.replace(/\D/g, '');
      if (!cpfPesquisa) {
        showError('clienteMensagem', 'Digite um CPF para pesquisar');
        return;
      }

      try {
        const res = await fetch(Endpoints.clientePorCpf(cpfPesquisa));
        if (res.status === 404) {
          showError('clienteMensagem', 'Cliente não encontrado.');
          await fetchClientes(); // recarrega a lista completa
          return;
        }
        if (!res.ok) throw new Error(`Erro ${res.status}: ${res.statusText}`);
        const cliente = await res.json();

        renderClientes([cliente]);
        el('clienteId').value = cliente.id || '';
        el('clienteNome').value = cliente.nome || '';
        el('clienteCpf').value = (cliente.cpf || '').replace(/^(\d{3})(\d{3})(\d{3})(\d{2})$/, "$1.$2.$3-$4");
        el('clienteTelefone').value = (cliente.telefone || '').replace(/^(\d{2})(\d{5})(\d{4})$/, "($1) $2-$3");
        el('clienteEmail').value = cliente.email || '';
        el('dataCadastro').value = (cliente.dataCadastro || '').split('T')[0] || '';
      } catch (error) {
        showError('clienteMensagem', 'Erro na pesquisa: ' + error.message);
        fetchClientes();
      }
    });
  };

  // Listar todos os clientes
  const fetchClientes = async () => {
    try {
      const response = await fetch(Endpoints.clientes);
      if (!response.ok) throw new Error(`Erro ${response.status}: ${response.statusText}`);
      const clientes = await response.json();
      renderClientes(clientes);
    } catch (error) {
      showError('clienteMensagem', 'Erro ao carregar clientes: ' + error.message);
    }
  };

  // Renderizar clientes na tabela
  const renderClientes = (clientes) => {
    const tbody = document.querySelector('#clientesTable tbody');
    if (!tbody) return;

    tbody.innerHTML = '';

    if (!clientes || clientes.length === 0) {
      tbody.innerHTML = `<tr><td colspan="6" class="text-center">Nenhum cliente cadastrado</td></tr>`;
      return;
    }

    clientes.forEach(cliente => {
      const cpfFormatado = cliente.cpf.replace(/^(\d{3})(\d{3})(\d{3})(\d{2})$/, "$1.$2.$3-$4");
      const telFormatado = cliente.telefone.replace(/^(\d{2})(\d{5})(\d{4})$/, "($1) $2-$3");
      const dataFormatada = formatarData(cliente.dataCadastro);

      tbody.innerHTML += `
        <tr>
          <td>${cliente.nome}</td>
          <td>${cpfFormatado}</td>
          <td>${telFormatado}</td>
          <td>${cliente.email}</td>
          <td>${dataFormatada}</td>
          <td>
            <button class="btn btn-sm btn-warning me-2" onclick="gerenciarClientes.editCliente(${cliente.id})">Editar</button>
            <button class="btn btn-sm btn-danger" onclick="gerenciarClientes.deleteCliente(${cliente.id}, '${cliente.nome.replace(/'/g, "\\'")}')">Excluir</button>
          </td>
        </tr>
      `;
    });
  };

  // Máscaras de input
  const setupMascaras = () => {
    const cpfInput = el('clienteCpf');
    const telInput = el('clienteTelefone');

    if (cpfInput) {
      cpfInput.addEventListener('input', function (e) {
        let v = e.target.value.replace(/\D/g, '').slice(0, 11);
        if (v.length <= 11) {
          v = v.replace(/(\d{3})(\d)/, '$1.$2');
          v = v.replace(/(\d{3})(\d)/, '$1.$2');
          v = v.replace(/(\d{3})(\d{1,2})$/, '$1-$2');
        }
        e.target.value = v;
      });
    }

    if (telInput) {
      telInput.addEventListener('input', function (e) {
        let v = e.target.value.replace(/\D/g, '').slice(0, 11);
        if (v.length <= 11) {
          v = v.replace(/^(\d{2})(\d)/g, '($1) $2');
          v = v.replace(/(\d{5})(\d{4})$/, '$1-$2');
        }
        e.target.value = v;
      });
    }
  };

  // Imprimir lista
  const printClientes = () => {
    const content = document.getElementById('print-area-clientes');
    if (!content) return;

    const printWindow = window.open('', '', 'width=1000,height=600');
    printWindow.document.write(`
      <html>
        <head>
          <title>Lista de Clientes - UsaCar</title>
          <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
          <style>
            body { padding: 30px; font-family: Arial, sans-serif; }
            table { width: 100%; border-collapse: collapse; margin-top: 20px; }
            th { background-color: #343a40; color: white; padding: 10px; }
            td { padding: 8px; border: 1px solid #dee2e6; }
            h2 { color: #343a40; margin-bottom: 20px; }
            @media print {
              body { padding: 0; margin: 0; }
              .btn { display: none; }
            }
          </style>
        </head>
        <body>
          <h2 class="text-center">📋 Lista de Clientes - UsaCar</h2>
          ${content.innerHTML}
          <div class="mt-4 text-end">
            <small>Emitido em: ${new Date().toLocaleDateString('pt-BR')}</small>
          </div>
        </body>
      </html>
    `);
    printWindow.document.close();
    printWindow.focus();
    
    setTimeout(() => {
      printWindow.print();
      printWindow.close();
    }, 500);
  };

  // Inicialização
  const init = () => {
    setupClienteForm();
    setupPesquisaCliente();
    setupMascaras();
    
    if (document.querySelector('#clientes.tab-pane.active')) {
      fetchClientes();
    }
  };

  return {
    init,
    fetchClientes,
    editCliente,
    deleteCliente,
    printClientes,
    clearForm
  };
})();

// ==============================
// Carregar Perfis no Select
// ==============================
const carregarPerfis = async () => {
  const select = el('perfil');
  if (!select) return;

  try {
    const response = await fetch(Endpoints.listarPerfis);
    if (!response.ok) {
      const errorData = await response.json().catch(() => ({}));
      throw new Error(errorData.message || `Erro ${response.status}: ${response.statusText}`);
    }

    const perfis = await response.json();
    if (!Array.isArray(perfis)) throw new Error('Formato de resposta inválido');

    select.innerHTML = '<option value="">Selecione um perfil</option>';
    perfis.forEach(p => {
      const option = document.createElement("option");
      option.value = p.id;
      option.textContent = p.nome;
      select.appendChild(option);
    });

  } catch (error) {
    console.error("Erro ao carregar perfis:", error);
    const perfisFallback = [
      { id: 1, nome: "ADMIN" }, { id: 2, nome: "VENDEDOR" }, { id: 3, nome: "GERENTE" }
    ];
    
    select.innerHTML = '<option value="">Selecione um perfil</option>';
    perfisFallback.forEach(p => {
      const option = document.createElement("option");
      option.value = p.id;
      option.textContent = p.nome;
      select.appendChild(option);
    });

    showError('usuarioMensagem', '⚠️ Perfis carregados em modo fallback.');
  }
};

// ==============================
// Cadastro de Usuário
// ==============================
(() => {
  const form = el('formUsuario');
  const msg = el('usuarioMensagem');
  if (!form || !msg) return;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    msg.innerHTML = '';
    
    const submitBtn = form.querySelector('button[type="submit"]');
    const originalText = submitBtn.innerHTML;
    submitBtn.disabled = true;
    submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm" role="status"></span> Cadastrando...';

    const nome = form.nome.value.trim();
    const cpf = form.cpf.value.trim().replace(/\D/g, '');
    const email = form.email.value.trim();
    const senha = form.senha.value;
    const perfilId = form.perfil.value;

    if (!nome || !cpf || !email || !senha || !perfilId) {
      showError('usuarioMensagem', 'Preencha todos os campos.');
      reabilitarBotao(submitBtn, originalText);
      return;
    }

    try {
      const response = await fetch(Endpoints.cadastrarUsuario, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nome, cpf, email, senha, perfilId: Number(perfilId) })
      });

      let data = {};
      const contentType = response.headers.get("content-type");
      if (contentType && contentType.includes("application/json")) {
        data = await response.json();
      }

      if (response.ok) {
        showSuccess('usuarioMensagem', '✅ Usuário cadastrado com sucesso!');
        form.reset();
      } else {
        if (data.errors && Array.isArray(data.errors)) {
          const erros = data.errors.map(err => `<li><b>${err.field || 'Erro'}</b>: ${err.message || err.defaultMessage}</li>`).join('');
          msg.innerHTML = `<div class="alert alert-danger"><strong>Erro de validação:</strong><ul class="mb-0">${erros}</ul></div>`;
        } else {
          showError('usuarioMensagem', `Erro ${response.status}: ${data?.message || data?.erro || response.statusText}`);
        }
      }
    } catch (error) {
      showError('usuarioMensagem', 'Erro de conexão: ' + error.message);
    } finally {
      reabilitarBotao(submitBtn, originalText);
    }
  });

  function reabilitarBotao(btn, texto) {
    if (btn) {
      btn.disabled = false;
      btn.innerHTML = texto;
    }
  }
})();

// ==============================
// Vendedores - Cadastro (POST /vendedor/vendedor)
// ==============================
(() => {
  const form = el('formVendedor');
  const msg = el('vendedorMensagem');
  if (!form || !msg) return;

  // habilita o botão "Salvar" (estava desabilitado no HTML)
  const submitBtn = form.querySelector('button[type="submit"]');
  if (submitBtn) submitBtn.disabled = false;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    msg.innerHTML = '';

    const dto = {
      nome: form.nome.value.trim(),
      cpf: (form.cpf.value || '').replace(/\D/g, ''),
      telefone: (form.telefone.value || '').replace(/\D/g, ''),
      email: (form.email.value || '').trim(),
      dataAdmissao: form.dataAdmissao.value,
      senha: form.senha.value
    };

    // validações simples no front
    if (!dto.nome || !dto.cpf || !dto.email || !dto.dataAdmissao || !dto.senha) {
      showError('vendedorMensagem', 'Preencha todos os campos obrigatórios.');
      return;
    }

    const original = submitBtn.innerHTML;
    submitBtn.disabled = true;
    submitBtn.innerHTML = '<span class="spinner-border spinner-border-sm"></span> Enviando...';

    try {
      const res = await fetch(Endpoints.cadastrarVendedor, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json', 'Accept': 'application/json' },
        body: JSON.stringify(dto)
      });

      let data = {};
      const ct = res.headers.get('content-type') || '';
      if (ct.includes('application/json')) data = await res.json();

      if (res.ok) {
        showSuccess('vendedorMensagem', data.mensagem || 'Vendedor cadastrado com sucesso.');
        form.reset();
      } else {
        // servidor pode devolver {erros: [...]}
        if (Array.isArray(data.erros)) {
          msg.innerHTML = `<div class="alert alert-danger"><strong>Erro de validação:</strong><ul class="mb-0">${
            data.erros.map(e => `<li>${e}</li>`).join('')
          }</ul></div>`;
        } else {
          showError('vendedorMensagem', data.message || data.erro || `Erro ${res.status}: ${res.statusText}`);
        }
      }
    } catch (err) {
      showError('vendedorMensagem', 'Erro ao comunicar com o servidor: ' + err.message);
    } finally {
      submitBtn.disabled = false;
      submitBtn.innerHTML = original;
    }
  });
})();

// ==============================
// Reajuste de Comissões
// ==============================
(() => {
  const form = el('formComissao');
  const out = el('resultadoComissao');
  if (!form || !out) return;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    out.innerHTML = '<div class="alert alert-info">Processando...</div>';

    const dataInicio = form.dataInicio.value;
    const dataFim = form.dataFim.value;
    const valorMinimoTotalVendas = parseFloat(form.valorMinimo.value);
    const percentualReajuste = parseFloat(form.percentualReajuste.value);
    const simulacao = form.simulacao.checked;

    if (!dataInicio || !dataFim || isNaN(valorMinimoTotalVendas) || isNaN(percentualReajuste)) {
      showError('resultadoComissao', 'Preencha todos os campos corretamente.');
      return;
    }

    try {
      const response = await fetch(Endpoints.reajustarComissoes, {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({ dataInicio, dataFim, valorMinimoTotalVendas, percentualReajuste, simulacao })
      });

      if (!response.ok) {
        const err = await response.json().catch(() => ({}));
        showError('resultadoComissao', `Erro: ${err.mensagem || err.erro || err.message || response.statusText}`);
        return;
      }

      const data = await response.json();
      if (!Array.isArray(data) || data.length === 0) {
        out.innerHTML = '<div class="alert alert-info">Nenhum vendedor atende aos critérios.</div>';
        return;
      }

      let tabela = `<div class="table-responsive"><table class="table table-striped table-dark"><thead><tr><th>Vendedor</th><th>Valor Total Vendas</th><th>Comissão Anterior</th><th>Comissão Reajustada</th></tr></thead><tbody>`;
      data.forEach(item => {
        tabela += `<tr><td>${item.vendedor || 'N/A'}</td><td>${BRL(item.valorTotalVendas)}</td><td>${BRL(item.comissaoAnterior)}</td><td>${BRL(item.comissaoReajustada)}</td></tr>`;
      });
      tabela += '</tbody></table></div>';
      out.innerHTML = tabela;

    } catch (error) {
      showError('resultadoComissao', 'Erro ao comunicar com o servidor: ' + error.message);
    }
  });
})();

// ==============================
// Estoque - Filtro Dinâmico (GET /carros/estoque)
// ==============================
(() => {
  const form = el('formEstoque');
  const out = el('resultadoEstoque');
  if (!form || !out) return;

  // habilita o botão (estava disabled no HTML)
  const btn = form.querySelector('button[type="submit"]');
  if (btn) btn.disabled = false;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    out.innerHTML = '<div class="alert alert-info">Buscando...</div>';

    const params = new URLSearchParams();
    const { marca, modelo, anoFabricacao, cor, kmMaxima, statusCarro } = form;

    if (marca.value) params.append('marca', marca.value.trim());
    if (modelo.value) params.append('modelo', modelo.value.trim());
    if (anoFabricacao.value) params.append('anoFabricacao', anoFabricacao.value);
    if (cor.value) params.append('cor', cor.value.trim());
    if (kmMaxima.value) params.append('kmMaxima', kmMaxima.value);
    if (statusCarro.value) params.append('status', statusCarro.value);

    const url = `${Endpoints.estoque}${params.toString() ? `?${params}` : ''}`;

    try {
      const res = await fetch(url);
      if (!res.ok) throw new Error(`Erro ${res.status}: ${res.statusText}`);
      const data = await res.json();

      if (!Array.isArray(data) || data.length === 0) {
        out.innerHTML = '<div class="alert alert-warning">Nenhum carro encontrado com os filtros informados.</div>';
        return;
      }

      const rows = data.map(c => {
        // Verificação segura de cada propriedade
        const marca = c?.marca || '—';
        const modelo = c?.modelo || '—';
        const anoFabricacao = c?.anoFabricacao ?? '—';
        const anoModelo = c?.anoModelo ?? '—';
        const placa = c?.placa || '—';
        const quilometragem = c?.quilometragem ?? 0;
        const preco = c?.precoCompra ?? c?.preco ?? 0;
        const cor = c?.cor || '—';
        const status = c?.status || '—';

        return `
          <tr>
            <td>${marca}</td>
            <td>${modelo}</td>
            <td>${anoFabricacao}</td>
            <td>${anoModelo}</td>
            <td>${placa}</td>
            <td class="text-end">${quilometragem.toLocaleString('pt-BR')}</td>
            <td class="text-end">${BRL(preco)}</td>
            <td>${cor}</td>
            <td><span class="badge bg-info">${status}</span></td>
          </tr>
        `;
      }).join('');

      out.innerHTML = `
        <div class="table-responsive">
          <table class="table table-striped table-dark align-middle">
            <thead>
              <tr>
                <th>Marca</th><th>Modelo</th><th>Ano Fab.</th><th>Ano Mod.</th><th>Placa</th>
                <th class="text-end">Km</th><th class="text-end">Preço</th><th>Cor</th><th>Status</th>
              </tr>
            </thead>
            <tbody>${rows}</tbody>
          </table>
        </div>`;
    } catch (err) {
      out.innerHTML = '';
      showError('resultadoEstoque', 'Erro ao buscar estoque: ' + err.message);
    }
  });
})();

// ==============================
// Histórico do Cliente (GET /cliente/{id}/historico-vendas)
// ==============================
(() => {
  const form = el('formHistoricoCliente');
  const out = el('historicoClienteOut');
  if (!form || !out) return;

  // habilita o botão (estava disabled no HTML)
  const btn = form.querySelector('button[type="submit"]');
  if (btn) btn.disabled = false;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    out.innerHTML = '<div class="alert alert-info">Buscando...</div>';

    const id = (form.clienteId.value || '').trim();
    if (!id || isNaN(id)) {
      out.innerHTML = '';
      showError('historicoClienteOut', 'Informe um ID de cliente válido.');
      return;
    }

    try {
      const res = await fetch(`${Endpoints.clienteById(id)}/historico-vendas`);
      if (res.status === 404) {
        out.innerHTML = '';
        showError('historicoClienteOut', 'Cliente não encontrado (404).');
        return;
      }
      if (!res.ok) throw new Error(`Erro ${res.status}: ${res.statusText}`);
      const data = await res.json();

      if (!Array.isArray(data) || data.length === 0) {
        out.innerHTML = '<div class="alert alert-warning">Este cliente não possui compras.</div>';
        return;
      }

      const cards = data.map(v => `
        <div class="card bg-secondary mb-3">
          <div class="card-body">
            <div class="d-flex justify-content-between align-items-center mb-2">
              <div>
                <strong>Data:</strong> ${v.dataVenda ? new Date(v.dataVenda).toLocaleDateString('pt-BR') : '—'}
              </div>
              <div class="text-end">
                <span class="badge bg-success">Valor: ${BRL(v.valorVenda || 0)}</span>
                <span class="badge bg-info ms-2">Comissão: ${BRL(v.valorComissao || 0)}</span>
              </div>
            </div>
            <div class="row">
              <div class="col-md-8">
                <strong>Carro:</strong> ${v?.carro?.marca || '—'} ${v?.carro?.modelo || ''} 
                ${v?.carro?.anoFabricacao ?? ''}/${v?.carro?.anoModelo ?? ''} 
                — ${v?.carro?.cor || '—'} — Placa: ${v?.carro?.placa || '—'}
              </div>
              <div class="col-md-4 text-md-end">
                <strong>Vendedor:</strong> ${v.vendedor || '—'}
              </div>
            </div>
          </div>
        </div>
      `).join('');

      out.innerHTML = cards;
    } catch (err) {
      out.innerHTML = '';
      showError('historicoClienteOut', 'Erro ao buscar histórico: ' + err.message);
    }
  });
})();

// ==============================
// Histórico Status Carro
// ==============================
(() => {
  const form = el('formHistorico');
  const section = el('historicoSection');
  const tbody = el('historicoBody');
  if (!form || !section || !tbody) return;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    tbody.innerHTML = '';
    section.style.display = 'none';

    const carroId = form.carroId.value.trim();
    if (!carroId || isNaN(carroId) || Number(carroId) < 1) {
      alert('Informe um ID de carro válido.');
      return;
    }

    try {
      const response = await fetch(Endpoints.historicoCarro(carroId));
      if (!response.ok) {
        const errData = await response.json().catch(() => ({}));
        alert(`Erro: ${errData.mensagem || errData.erro || errData.message || response.statusText}`);
        return;
      }

      const data = await response.json();
      if (!Array.isArray(data) || data.length === 0) {
        alert('Nenhum histórico encontrado para esse carro.');
        return;
      }

      data.forEach(item => {
        const tr = document.createElement('tr');
        const dataHora = item.dataHora ? new Date(item.dataHora).toLocaleString('pt-BR') : 'N/A';
        tr.innerHTML = `<td>${dataHora}</td><td>${item.statusAnterior || 'N/A'}</td><td>${item.novoStatus || 'N/A'}</td><td>${item.usuarioResponsavel || 'N/A'}</td>`;
        tbody.appendChild(tr);
      });

      section.style.display = 'block';
    } catch (error) {
      alert('Erro ao comunicar com o servidor.');
    }
  });
})();

// ==============================
// Cancelar Venda
// ==============================
(() => {
  const form = el('formCancelarVenda');
  const msg = el('mensagemContainer');
  if (!form || !msg) return;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    msg.innerHTML = '<div class="alert alert-info">Processando...</div>';

    const vendaId = form.vendaId.value.trim();
    if (!vendaId || isNaN(vendaId) || Number(vendaId) < 1) {
      showError('mensagemContainer', 'Informe um ID de venda válido.');
      return;
    }

    try {
      const response = await fetch(Endpoints.cancelarVenda(vendaId), { method: 'PUT' });
      let data = {};
      const contentType = response.headers.get("content-type");
      if (contentType && contentType.includes("application/json")) {
        data = await response.json();
      }

      if (response.ok) {
        showSuccess('mensagemContainer', data.mensagem || data.message || '✅ Venda cancelada com sucesso!');
      } else {
        showError('mensagemContainer', data.erro || data.error || data.message || '❌ Erro ao cancelar venda.');
      }
    } catch (error) {
      showError('mensagemContainer', '❌ Erro ao comunicar com o servidor: ' + error.message);
    }
  });
})();

// ==============================
// Ranking de Marcas (GET /relatorios/marcas-mais-vendidas)
// ==============================
(() => {
  const form = el('formRanking');
  const out = el('resultadoRanking');
  if (!form || !out) return;

  // habilita o botão (estava disabled no HTML)
  const btn = form.querySelector('button[type="submit"]');
  if (btn) btn.disabled = false;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    out.innerHTML = '<div class="alert alert-info">Gerando...</div>';

    const dataInicio = form.dataInicio.value || '';
    const dataFim = form.dataFim.value || '';

    try {
      const res = await fetch(Endpoints.rankingMarcas(dataInicio, dataFim));
      if (!res.ok) throw new Error(`Erro ${res.status}: ${res.statusText}`);
      const data = await res.json();

      if (!Array.isArray(data) || data.length === 0) {
        out.innerHTML = '<div class="alert alert-warning">Sem dados para o período informado.</div>';
        return;
      }

      const rows = data.map(m => `
        <tr>
          <td>${m.marca || '—'}</td>
          <td class="text-end">${m.quantidadeVendida ?? 0}</td>
          <td class="text-end">${BRL(m.valorTotalVendido || 0)}</td>
          <td class="text-end">${BRL(m.ticketMedio || 0)}</td>
        </tr>
      `).join('');

      out.innerHTML = `
        <div class="table-responsive">
          <table class="table table-striped table-dark align-middle">
            <thead>
              <tr><th>Marca</th><th class="text-end">Qtde</th><th class="text-end">Total Vendido</th><th class="text-end">Ticket Médio</th></tr>
            </thead>
            <tbody>${rows}</tbody>
          </table>
        </div>`;
    } catch (err) {
      out.innerHTML = '';
      showError('resultadoRanking', 'Erro ao gerar ranking: ' + err.message);
    }
  });
})();

// ==============================
// Relatório de Vendas por Período
// ==============================
(() => {
  const form = el('formRelatorio');
  const out = el('resultadoRelatorio');
  const msg = el('relatorioMensagem');
  if (!form || !out || !msg) return;

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    out.innerHTML = '';
    msg.innerHTML = '<div class="alert alert-info">Gerando relatório...</div>';

    const dataInicio = form.dataInicio.value;
    const dataFim = form.dataFim.value;

    if (!dataInicio || !dataFim) {
      showError('relatorioMensagem', 'Informe Data Início e Data Fim.');
      return;
    }

    try {
      const response = await fetch(Endpoints.relatorioVendas(dataInicio, dataFim));
      let data = {};
      const contentType = response.headers.get("content-type");
      if (contentType && contentType.includes("application/json")) {
        data = await response.json();
      }

      if (!response.ok) {
        const errorMsg = data?.erro || data?.error || data?.message || response.statusText;
        showError('relatorioMensagem', `Erro ${response.status}: ${errorMsg}`);
        return;
      }

      if (!Array.isArray(data) || data.length === 0) {
        msg.innerHTML = '<div class="alert alert-info">Nenhum vendedor possui vendas finalizadas no período.</div>';
        return;
      }

      const html = data.map(item => {
        const header = `<div class="d-flex flex-wrap justify-content-between align-items-center mb-2"><div><h5 class="mb-0">${item.nomeVendedor || 'N/A'}</h5><small class="text-light">CPF: ${item.cpfVendedor || 'N/A'}</small></div><div class="text-end"><span class="badge bg-info me-2">Qtde: ${item.quantidadeVendas || 0}</span><span class="badge bg-success">Total: ${BRL(item.valorTotalVendido || 0)}</span></div></div>`;
        const linhas = (item.vendas || []).map(v => `<tr><td>${v.id || 'N/A'}</td><td>${v.data ? new Date(v.data).toLocaleDateString('pt-BR') : 'N/A'}</td><td>${v.cliente || 'N/A'}</td><td>${v.veiculo || 'N/A'}</td><td class="text-end">${BRL(v.valor || 0)}</td></tr>`).join('');
        const tabela = linhas ? `<div class="table-responsive"><table class="table table-striped table-dark align-middle"><thead><tr><th>ID</th><th>Data</th><th>Cliente</th><th>Veículo</th><th class="text-end">Valor</th></tr></thead><tbody>${linhas}</tbody></table></div>` : '<div class="alert alert-warning mt-2">Nenhuma venda detalhada</div>';
        return `<div class="card bg-secondary mb-4"><div class="card-body">${header}${tabela}</div></div>`;
      }).join('');

      out.innerHTML = html;
      msg.innerHTML = '';
    } catch (error) {
      showError('relatorioMensagem', 'Erro ao comunicar com o servidor: ' + error.message);
    }
  });
})();

// ==============================
// INICIALIZAÇÃO GERAL
// ==============================
document.addEventListener("DOMContentLoaded", function() {
  gerenciarClientes.init();
  carregarPerfis();
  console.log('Sistema UsaCar inicializado');
});

// Export para uso global
window.gerenciarClientes = gerenciarClientes;