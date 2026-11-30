# Sistema de Gestão de Plano de Saúde (Java)

Aplicação de console desenvolvida em Java puro para simular as operações básicas de uma operadora de saúde, aplicando conceitos fundamentais de **Programação Orientada a Objetos (POO)**, encapsulamento, composição de objetos, manipulação de arrays e validação de integridade de dados.

---

## 📋 Funcionalidades

O sistema opera através de um menu interativo via terminal com as seguintes opções:

1. **Cadastrar Beneficiário:** Registra um novo cliente (nome, CPF e idade) associando-o a uma das modalidades de plano disponíveis (**Básico**, **Intermediário** ou **Avançado**), exibindo o valor da mensalidade e impedindo CPFs duplicados ou cadastros acima da capacidade do sistema.
2. **Registrar Atendimento:** Vincula um procedimento médico (tipo e valor) a um beneficiário existente localizado pelo CPF e calcula automaticamente o valor da coparticipação devida.
3. **Listar Beneficiários:** Exibe todos os beneficiários cadastrados na operadora com seus respectivos dados pessoais e plano contratado.
4. **Calcular Coparticipação por CPF:** Soma e exibe o valor total de coparticipação acumulada em todos os atendimentos de um beneficiário específico.
0. **Sair:** Encerra a execução do sistema.

---

## 🏗️ Arquitetura do Projeto

O projeto está organizado em dois pacotes principais (`plano01.main` e `plano01.test`), separando as regras de negócio da interface de execução:

```text
src/
└── plano01/
    ├── main/
    │   ├── Plano.java            # Modelo das modalidades de plano (mensalidade e % de coparticipação)
    │   ├── Beneficiario.java     # Modelo do cliente e associação com seu Plano
    │   ├── Atendimento.java      # Modelo de procedimento e cálculo individual de coparticipação
    │   └── Operadora.java        # Gerenciador central dos arrays, buscas, cadastros e relatórios
    └── test/
        └── PlanoDeSaudeTest01.java # Classe principal (main) com o menu interativo via Scanner