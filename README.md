# Desafio Back-end - Sistema de Cadastro de Clientes

Este projeto consiste em um sistema de gerenciamento e cadastro de clientes com controle de perfis de acesso (Admin e Padrão), desenvolvido como parte do processo seletivo da segunda etapa.

## 🛠️ Tecnologias Utilizadas
- **Java 8** (Compatibilidade e robustez)
- **Spring Boot 2.7.18** (Estrutura do microsserviço)
- **Spring Security** (Autenticação Basic Auth e controle de privilégios)
- **Spring Cloud OpenFeign** (Integração limpa com a API do ViaCEP)
- **Hibernate / Spring Data JPA** (Persistência de dados)
- **H2 Database** (Banco de dados em memória para facilidade de avaliação)
- **Lombok** (Produtividade e código limpo)
- **Maven** (Gerenciador de dependências)

## 📌 Principais Práticas Aplicadas
- **Clean Architecture / Layered Architecture**: Divisão clara entre Controllers, Services, DTOs e Entities.
- **Data Transfer Objects (DTOs)**: Isolamento completo da camada de banco de dados da camada de exposição da API.
- **Validação de Entrada (Bean Validation)**: Tratamento de regras de negócio complexas via anotações nas requisições.
- **Tratamento Global de Exceções**: Retornos de erro padronizados e amigáveis para o cliente da API.

## 🚀 Como Executar o Projeto
1. Certifique-se de ter o **Java 8** e o **Maven** instalados.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/Matheusleal98/desafio-backend-cadastro-clientes.git](https://github.com/Matheusleal98/desafio-backend-cadastro-clientes.git)