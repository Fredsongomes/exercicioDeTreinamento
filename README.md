# Exercícios de Lógica de Programação e POO em Java

Exercícios de **Lógica de Programação**, **Programação Orientada a Objetos (POO)** e **Expressões Lambda** em Java.

Os exercícios estão organizados por tema, do básico (entrada e saída de dados) até herança, interfaces e lambdas. Cada pasta tem um `README.md` com o que o programa faz.

## Tecnologias

- Java 26
- Maven

## Estrutura do projeto

```
src/main/java/com/
├── logica/   → 35 exercícios de Lógica de Programação (ex01 a ex35)
├── poo/      → 18 exercícios de Programação Orientada a Objetos (ex01 a ex018)
└── lambda/   → 5 exercícios de Expressões Lambda (ex01 a ex05)
```

## Exercícios

### Parte 1 — Lógica de Programação

#### Fundamentos: entrada, saída, variáveis, operadores e constantes

| Nº | Exercício |
|---|---|
| 01 | [Entrada de Dados e Operadores Aritméticos: Soma de Dois Números](src/main/java/com/logica/ex01_soma_dois_numeros) |
| 02 | [Operadores Aritméticos: As Quatro Operações](src/main/java/com/logica/ex02_operacoes_aritmeticas) |
| 03 | [Operadores Aritméticos: Cálculo de Consumo Médio](src/main/java/com/logica/ex03_calculo_consumo_medio) |
| 04 | [Entrada de Dados e Cálculo Percentual: Salário com Comissão](src/main/java/com/logica/ex04_salario_vendedor_comissao) |
| 05 | [Operadores Aritméticos: Média Aritmética de Notas](src/main/java/com/logica/ex05_calculo_media_aluno) |
| 06 | [Variáveis e Atribuição: Troca de Valores com Variável Auxiliar](src/main/java/com/logica/ex06_troca_de_valores) |
| 07 | [Operadores Aritméticos: Conversão de Celsius para Fahrenheit](src/main/java/com/logica/ex07_conversao_celsius_fahrenheit) |
| 08 | [Operadores Aritméticos: Conversão de Dólar para Real](src/main/java/com/logica/ex08_conversao_dolar_real) |
| 09 | [Constantes e Operadores Aritméticos: Rendimento da Poupança](src/main/java/com/logica/ex09_rendimento_poupanca) |
| 10 | [Operadores Aritméticos: Cálculo de Prestações](src/main/java/com/logica/ex10_calculo_prestacoes) |
| 11 | [Cálculo Percentual: Preço de Venda de Produto](src/main/java/com/logica/ex11_preco_venda_produto) |
| 12 | [Constantes e Cálculo Percentual: Custo do Carro ao Consumidor](src/main/java/com/logica/ex12_calculo_custo_carro) |

#### Estruturas condicionais (`if`, `else if`, `else`) e operadores lógicos

| Nº | Exercício |
|---|---|
| 13 | [Estrutura Condicional Simples (if): Número Maior que Dez](src/main/java/com/logica/ex13_numero_maior_que_dez) |
| 14 | [Estrutura Condicional Composta (if/else): Maior entre Dois Números](src/main/java/com/logica/ex14_maior_entre_dois_numeros) |
| 15 | [Operadores Lógicos: Verificação de Número em Intervalo](src/main/java/com/logica/ex15_numero_no_intervalo) |
| 16 | [Estrutura Condicional Encadeada (if/else if/else): Situação do Aluno](src/main/java/com/logica/ex16_classificacao_media_aluno) |
| 23 | [Estrutura Condicional Encadeada: Verificação de Múltiplas Condições](src/main/java/com/logica/ex23_condicoes_multiplas) |
| 25 | [Estruturas Condicionais Aninhadas: Comparação de Dois Números](src/main/java/com/logica/ex25_comparacao_dois_numeros) |
| 30 | [Métodos da Classe Math: Ordenação de Três Valores](src/main/java/com/logica/ex30_ordem_crescente) |
| 32 | [Condicionais Aninhadas e Operadores Lógicos: Classificação de Triângulos](src/main/java/com/logica/ex32_tipo_triangulo) |
| 33 | [Estrutura Condicional Encadeada e Constantes: Salário de Professores](src/main/java/com/logica/ex33_salario_professores) |
| 34 | [Estrutura Condicional Encadeada com Intervalos: Categoria de Nadador](src/main/java/com/logica/ex34_categoria_nadador) |
| 35 | [Estrutura Condicional Encadeada e Constantes: Conta de Luz](src/main/java/com/logica/ex35_conta_de_luz) |

#### Estrutura de seleção (`switch-case`)

| Nº | Exercício |
|---|---|
| 26 | [Estrutura de Seleção (switch-case): Número por Extenso](src/main/java/com/logica/ex26_numero_por_extenso) |
| 29 | [Estrutura de Seleção (switch-case): Mês do Ano](src/main/java/com/logica/ex29_mes_do_ano) |
| 31 | [Estrutura de Seleção (switch) com char: Calculadora de Operadores](src/main/java/com/logica/ex31_calculadora_operadores) |

#### Estruturas de repetição (`for`, `while`, `do-while`), contadores e acumuladores

| Nº | Exercício |
|---|---|
| 17 | [Estrutura de Repetição (for) e Contador: Números em um Intervalo](src/main/java/com/logica/ex17_contagem_numeros_intervalo) |
| 18 | [Estrutura de Repetição (for) com Múltiplos Contadores: Maioridade](src/main/java/com/logica/ex18_classificacao_maioridade) |
| 19 | [Estrutura de Repetição (for) e Comparação de Strings: Homens e Mulheres](src/main/java/com/logica/ex19_contagem_homens_e_mulheres) |
| 20 | [Estrutura de Repetição (do-while) e Acumuladores: Desconto por Ano do Carro](src/main/java/com/logica/ex20_desconto_carros_por_ano) |
| 21 | [Repetição com Quantidade Variável e Condições Compostas: Aptidão ao Serviço Militar](src/main/java/com/logica/ex21_apitdao_servico_militar) |
| 22 | [Estrutura de Repetição (for), Acumuladores e Médias: Lucro ou Prejuízo](src/main/java/com/logica/ex22_lucro_prejuizo_produtos) |
| 24 | [Repetição com Quantidade Variável e Condicionais: Positivo, Negativo ou Zero](src/main/java/com/logica/ex24_positivo_negativo_zero) |
| 27 | [Estrutura de Repetição (while) com Valor Sentinela: Desconto por Combustível](src/main/java/com/logica/ex27_desconto_carros_combustivel) |
| 28 | [Repetição e Condicionais por Faixas: Reajuste Salarial](src/main/java/com/logica/ex28_reajuste_salarial) |

### Parte 2 — Programação Orientada a Objetos

#### Classes, objetos, construtores e encapsulamento

| Nº | Exercício |
|---|---|
| 01 | [Classes, Objetos e Encapsulamento: Pessoa](src/main/java/com/poo/ex01_pessoa_getters_setters) |
| 02 | [Construtores e Sobrecarga: Conta Corrente](src/main/java/com/poo/ex02_conta_corrente_construtor) |
| 03 | [Métodos com Retorno e Estado do Objeto: Bomba de Combustível](src/main/java/com/poo/ex03_bomba_combustivel) |
| 04 | [Controle de Estado e Regras de Negócio: Elevador](src/main/java/com/poo/ex04_elevador) |
| 05 | [Constantes de Classe e Métodos de Cálculo: Média Ponderada do Aluno](src/main/java/com/poo/ex05_aluno_calculo_media) |
| 06 | [Encapsulamento com Validação nos Setters: Invoice](src/main/java/com/poo/ex06_invoice_getters_setters) |
| 07 | [Encapsulamento e Métodos de Cálculo: Salário Anual do Funcionário](src/main/java/com/poo/ex07_funcionario_salario_anual) |
| 08 | [Métodos Privados, Validação e Comparação de Objetos: Data](src/main/java/com/poo/ex08_data_comparacao) |
| 10 | [Classes, Encapsulamento e switch com String: Jogador de Futebol](src/main/java/com/poo/ex010_jogador_futebol) |
| 14 | [Encapsulamento com Validação nos Setters: Fatura](src/main/java/com/poo/ex014_fatura__getters_setters) |
| 16 | [Estado Interno e Regras de Negócio: Carro, Combustível e Distância](src/main/java/com/poo/ex016_carro_combustivel_distancia) |

#### Membros estáticos, composição, arrays e coleções

| Nº | Exercício |
|---|---|
| 09 | [Composição de Objetos e Arrays: Controle de Assentos de Voo](src/main/java/com/poo/ex09_voo_controle_assentos) |
| 12 | [Array de Objetos: Agenda de Pessoas](src/main/java/com/poo/ex012_agenda_array_objetos) |
| 15 | [Membros Estáticos (static): Contador de Funcionários](src/main/java/com/poo/ex015_funcionario_static_aumento) |
| 17 | [Coleções (ArrayList) e Relacionamento entre Classes: Agenda de Compromissos](src/main/java/com/poo/ex017_agenda_compromissos) |

#### Herança, sobrescrita e interfaces

| Nº | Exercício |
|---|---|
| 11 | [Herança e Sobrescrita de Métodos: Ingresso Comum e VIP](src/main/java/com/poo/ex011_ingresso_heranca) |
| 13 | [Herança e Extensão de Funcionalidades: Calculadora Científica](src/main/java/com/poo/ex013_calculadora_heranca) |
| 18 | [Interfaces e Encapsulamento: Controle Remoto](src/main/java/com/poo/ex018_controle_remoto_encapsulamento) |

### Parte 3 — Expressões Lambda

#### Interfaces funcionais, lambdas e coleções

| Nº | Exercício |
|---|---|
| 01 | [Interface Funcional e Expressão Lambda: Multiplicação de Dois Números](src/main/java/com/lambda/ex01_multiplicacao_interface_funcional) |
| 02 | [Expressão Lambda com String: Conversão para Maiúsculas](src/main/java/com/lambda/ex02_string_maiuscula) |
| 03 | [Expressão Lambda com Coleções (replaceAll): Lista Multiplicada por Três](src/main/java/com/lambda/ex03_lista_multiplicada_por_tres) |
| 04 | [Expressão Lambda com Coleções (sort): Ordenação Alfabética](src/main/java/com/lambda/ex04_ordenacao_alfabetica) |
| 05 | [Expressão Lambda e Exceções: Divisão com ArithmeticException](src/main/java/com/lambda/ex05_divisao_com_excecao) |

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/Fredsongomes/exercicioDeTreinamento.git
   ```
2. Abra o projeto em uma IDE com suporte a Maven (por exemplo, IntelliJ IDEA).
3. Execute a classe que contém o método `main` do exercício desejado. Nos exercícios de POO, é a classe de teste (`...Teste` / `Teste...`).
