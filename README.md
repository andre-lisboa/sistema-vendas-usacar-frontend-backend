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














