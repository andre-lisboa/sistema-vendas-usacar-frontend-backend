# Sistema de Vendas - Projeto Acadêmico

Este é um projeto acadêmico desenvolvido para a disciplina de **Análise e Desenvolvimento de Sistemas** no Instituto Federal de Sergipe.  
O objetivo é implementar um **sistema completo (front-end + back-end)** para gerenciar vendas, vendedores e relatórios de desempenho.

---

## 🚀 Funcionalidades

### 🔹 Back-end (Spring Boot + JPA + SQL Server)
- Cadastro de vendedores e clientes.
- Registro de veículos e vendas.
- Cancelamento de vendas.
- Relatórios de vendas por período com detalhamento por vendedor.
- Cadastro de usuários com senha criptografada (BCrypt) e perfis de acesso.

### 🔹 Front-end (HTML + CSS + JavaScript + Bootstrap)
- Interface simples e responsiva.
- Formulários para cadastro de usuários e vendas.
- Tela de consulta de relatórios.
- Consumo da API REST do back-end usando `fetch`.

---

## 🛠️ Tecnologias Utilizadas

- **Back-end:**
  - Java 17
  - Spring Boot 3.x
  - Spring Data JPA / Hibernate
  - Spring Validation
  - Spring Security (para criptografia de senha)
  - Banco de Dados: H2

- **Front-end:**
  - HTML5
  - CSS3
  - JavaScript (ES6+)
  - Bootstrap 5

---

## 📂 Estrutura do Projeto
/vendas
├── backend/ # Código do Spring Boot
├── frontend/ # Páginas HTML, CSS e JS
└── README.md # Este arquivo


2️⃣ Rodar o Back-end

Importar o projeto backend/ no IntelliJ ou Eclipse.
A API estará disponível em: http://localhost:8080/api

3️⃣ Rodar o Front-end

Abrir o arquivo frontend/index.html no navegador.

O front consome a API em http://localhost:8080/api.

📊 Exemplos de Endpoints
Relatório de Vendas

GET /api/vendas/relatorio?inicio=2025-01-01&fim=2025-01-31

Resposta:

[
  {
    "vendedor": {
      "nome": "Carlos Almeida",
      "cpf": "123.456.789-00"
    },
    "quantidadeVendas": 3,
    "valorTotalVendido": 350000.00,
    "vendas": [
      {
        "id": 101,
        "data": "2025-01-05",
        "cliente": "João Pereira",
        "veiculo": "Toyota Corolla 2023",
        "valor": 120000.00
      }
    ]
  }
]

📖 Observações

Este projeto é estritamente acadêmico, criado para fins de estudo e prática.

Não deve ser utilizado em produção sem ajustes de segurança e performance.

Código disponível para consulta, aprendizado e colaboração.

👨‍💻 Autor

Andre Lisbo

Tutor: Professor Glauco

Curso de Análise e Desenvolvimento de Sistemas – IFS


<img width="1907" height="980" alt="image" src="https://github.com/user-attachments/assets/30dd69c6-0fac-45f6-af1d-35b00b4d1f2f" />

<img width="1885" height="962" alt="image" src="https://github.com/user-attachments/assets/344db178-348e-4114-ae4c-547210a9f786" />

<img width="1893" height="971" alt="image" src="https://github.com/user-attachments/assets/f1ab25f3-bb77-43c5-808d-921d095bd86e" />

<img width="1898" height="976" alt="image" src="https://github.com/user-attachments/assets/5051e120-3d15-4bd1-b6c3-f598cef39d21" />

<img width="1893" height="944" alt="image" src="https://github.com/user-attachments/assets/bef72409-cd86-4640-a2ff-7e2bc505d6c6" />

<img width="1907" height="976" alt="image" src="https://github.com/user-attachments/assets/c0fe1682-aeeb-4e13-8fc6-1100e0cc50da" />

<img width="1888" height="909" alt="image" src="https://github.com/user-attachments/assets/71851662-5cc4-4975-ad36-f889b96bd2a4" />

<img width="1910" height="984" alt="image" src="https://github.com/user-attachments/assets/a6e69b45-5a7e-4452-927e-07571c88f771" />

<img width="1907" height="977" alt="image" src="https://github.com/user-attachments/assets/b901bd36-75bf-4b1a-abb6-4403a621bfe1" />

<img width="1886" height="969" alt="image" src="https://github.com/user-attachments/assets/92de640a-d212-414f-afd5-637c3262ee39" />


#################################### PARA TESTE NO H2, SEGUE ISCRIPT PARA TESTE ###################################################

OBS: NÃO ESTÃO TODAS AS FUNCIONALIDADES NO INSCRIPT

-- Inserir StatusCarro
INSERT INTO status_carro (id, nome) VALUES (1,'Disponível');
INSERT INTO status_carro (id, nome) VALUES (2,'Reservado');
INSERT INTO status_carro (id, nome) VALUES (3,'Vendido');
INSERT INTO status_carro (id, nome) VALUES (4,'Em manutenção');

-- ===== Marca / Modelo / Cor =====
INSERT INTO Marca (id, nome) VALUES (1, 'Ford');
INSERT INTO Marca (id, nome) VALUES (2, 'Toyota');
INSERT INTO Marca (id, nome) VALUES (3, 'Honda');
INSERT INTO Marca (id, nome) VALUES (4, 'Chevrolet');
INSERT INTO Marca (id, nome) VALUES (5, 'Hyundai');
INSERT INTO Marca (id, nome) VALUES (6, 'Fiat');

INSERT INTO Modelo (id, nome, marcaid) VALUES (1, 'Ka', 1);
INSERT INTO Modelo (id, nome, marcaid) VALUES (2, 'Corolla', 2);
INSERT INTO Modelo (id, nome, marcaid) VALUES (3, 'Civic', 3);
INSERT INTO Modelo (id, nome, marcaid) VALUES (4, 'Onix', 4);
INSERT INTO Modelo (id, nome, marcaid) VALUES (5, 'HB20', 5);
INSERT INTO Modelo (id, nome, marcaid) VALUES (6, 'Argo', 6);
INSERT INTO Modelo (id, nome, marcaid) VALUES (7, 'Tracker', 4);

INSERT INTO Cor (id, nome) VALUES (1, 'Prata');
INSERT INTO Cor (id, nome) VALUES (2, 'Preto');
INSERT INTO Cor (id, nome) VALUES (3, 'Branco');
INSERT INTO Cor (id, nome) VALUES (4, 'Vermelho');
INSERT INTO Cor (id, nome) VALUES (5, 'Azul');
INSERT INTO Cor (id, nome) VALUES (6, 'Cinza');

-- ===== Perfis =====
INSERT INTO perfil (id, nome, descricao) VALUES (1, 'ADMIN', 'Administrador do sistema');
INSERT INTO perfil (id, nome, descricao) VALUES (2, 'VENDEDOR', 'Vendedor de veículos');
INSERT INTO perfil (id, nome, descricao) VALUES (3, 'CLIENTE', 'Cliente comprador');

-- ===== Vendedores =====
INSERT INTO Vendedor (id, nome, cpf, telefone, email, data_Admissao, senha)
VALUES (10, 'Paulo Andrade', '12345678901', '79911112222', 'paulo@usacar.com', DATE '2020-01-10', '123');

INSERT INTO Vendedor (id, nome, cpf, telefone, email, data_Admissao, senha)
VALUES (11, 'Luciana Ramos', '98765432100', '79933334444', 'luciana@usacar.com', DATE '2019-05-20', '123');

INSERT INTO Vendedor (id, nome, cpf, telefone, email, data_Admissao, senha)
VALUES (12, 'Carlos Santos', '45678912345', '79955556666', 'carlos@usacar.com', DATE '2021-03-15', '123');

-- ===== Clientes =====
INSERT INTO Cliente (id, nome, cpf, telefone, email, data_Cadastro)
VALUES (20, 'João Silva', '11122233344', '79955556666', 'joao@cliente.com', DATE '2024-01-01');

INSERT INTO Cliente (id, nome, cpf, telefone, email, data_Cadastro)
VALUES (21, 'Maria Souza', '55566677788', '79977778888', 'maria@cliente.com', DATE '2024-03-10');

INSERT INTO Cliente (id, nome, cpf, telefone, email, data_Cadastro)
VALUES (22, 'Pedro Oliveira', '99988877766', '79999990000', 'pedro@cliente.com', DATE '2024-04-15');

INSERT INTO Cliente (id, nome, cpf, telefone, email, data_Cadastro)
VALUES (23, 'Ana Costa', '33344455500', '79911113333', 'ana@cliente.com', DATE '2024-05-20');

-- ===== Carros =====
-- Carros Vendidos
INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (33, 2019, 2020, 'ABC1D23', 50000, 30000.00, TIMESTAMP '2024-06-01 10:00:00', 1, 1, 3);

INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (34, 2020, 2021, 'DEF4G56', 42000, 35000.00, TIMESTAMP '2024-06-10 15:00:00', 2, 2, 3);

INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (35, 2021, 2022, 'HIJ7K89', 30000, 45000.00, TIMESTAMP '2024-07-20 09:00:00', 3, 3, 3);

-- Carros Disponíveis
INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (36, 2023, 2024, 'KLM8N90', 15000, 95000.00, TIMESTAMP '2024-07-15 14:00:00', 2, 2, 1);

INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (37, 2022, 2023, 'OPQ1R23', 20000, 85000.00, TIMESTAMP '2024-07-10 11:00:00', 3, 3, 1);

INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (38, 2024, 2024, 'STU4V56', 5000, 65000.00, TIMESTAMP '2024-07-05 16:00:00', 4, 1, 1);

INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (39, 2023, 2024, 'WXY7Z89', 12000, 90000.00, TIMESTAMP '2024-07-01 09:00:00', 5, 4, 1);

INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (40, 2024, 2024, 'ZAB0C12', 8000, 55000.00, TIMESTAMP '2024-06-25 13:00:00', 6, 4, 1);

-- Carro Reservado
INSERT INTO Carro (id, anofabricacao, anomodelo, placa, quilometragem, precocompra, datacadastro, modeloid, corid, statusid)
VALUES (41, 2024, 2024, 'CDE3F45', 1000, 110000.00, TIMESTAMP '2024-07-18 10:00:00', 7, 6, 2);

-- ===== Vendas =====
-- Vendas de Janeiro a Julho 2024
INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (100, DATE '2024-01-15', 3, 98000.00, 4900.00, 33, 20, 10);

INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (101, DATE '2024-02-20', 3, 125000.00, 6250.00, 34, 21, 11);

INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (102, DATE '2024-03-10', 3, 105000.00, 5250.00, 35, 22, 12);

INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (103, DATE '2024-04-05', 3, 88000.00, 4400.00, 36, 23, 10);

INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (104, DATE '2024-05-15', 3, 75000.00, 3750.00, 37, 20, 11);

INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (105, DATE '2024-06-20', 3, 92000.00, 4600.00, 38, 21, 12);

-- Venda RECENTE (para testar cancelamento - use CURRENT_DATE ou data atual)
INSERT INTO Venda (id, dataVenda, status, valorVenda, valorComissao, carroID, clienteID, vendedorID)
VALUES (106, CURRENT_DATE, 3, 90000.00, 4500.00, 39, 22, 10);

-- ===== Comissões =====
INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (200, 100, 4900.00, DATE '2024-01-15');

INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (201, 101, 6250.00, DATE '2024-02-20');

INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (202, 102, 5250.00, DATE '2024-03-10');

INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (203, 103, 4400.00, DATE '2024-04-05');

INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (204, 104, 3750.00, DATE '2024-05-15');

INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (205, 105, 4600.00, DATE '2024-06-20');

INSERT INTO Comissao (id, venda_ID, valor, data)
VALUES (206, 106, 4500.00, CURRENT_DATE);

-- ===== Histórico de status do Carro 33 =====
INSERT INTO Historico_Status_Carro (id, carroid, status_Anterior, novo_Status, data_Hora, usuario_Responsavel)
VALUES (1000, 33, 'Disponível', 'Reservado', TIMESTAMP '2024-01-10 14:30:00', 'admin@usacar.com');

INSERT INTO Historico_Status_Carro (id, carroid, status_Anterior, novo_Status, data_Hora, usuario_Responsavel)
VALUES (1001, 33, 'Reservado', 'Vendido', TIMESTAMP '2024-01-12 10:20:00', 'admin@usacar.com');

-- ===== Usuários (se necessário) =====
INSERT INTO usuario (id, nome, cpf, email, senha, perfil_id)
VALUES (1, 'Admin Sistema', '99988877766', 'admin@usacar.com', '123', 1);

INSERT INTO usuario (id, nome, cpf, email, senha, perfil_id)
VALUES (2, 'Vendedor Teste', '88877766655', 'vendedor@usacar.com', '123', 2);

######################################################################################

Para testar os endpoints:
Relatório de Comissões: Use datas entre 2024-01-01 e 2024-07-31

Consulta de Estoque: Filtre por marca "Toyota" ou status "Disponível"

Histórico Cliente: Use IDs 20, 21, 22 ou 23

Cancelar Venda: Use ID 106 (venda recente)

Ranking Marcas: Use datas entre 2024-01-01 e 2024-07-31
















