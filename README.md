# 📊 API de Transações e Estatísticas

Esta é uma API REST desenvolvida com **Spring Boot** para gerenciamento de transações financeiras em memória, permitindo o cálculo de estatísticas em tempo real.

---

## 🚀 Funcionalidades

A aplicação oferece:

* ➕ Registro de transações
* ❌ Remoção de todas as transações
* 📈 Cálculo de estatísticas (mínimo, máximo, média, soma e quantidade)

---

## 🧠 Regras de Negócio

### ➕ Criar Transação

Ao registrar uma transação, são aplicadas as seguintes validações:

* O valor deve ser **maior que zero**
* A data/hora não pode estar **no futuro**

Caso alguma regra seja violada, a API retorna:

```
422 Unprocessable Entity
```

---

### ❌ Limpar Transações

* Remove todas as transações armazenadas em memória

---

### 📈 Estatísticas

* As estatísticas são calculadas com base nas transações armazenadas
* Utiliza `DoubleSummaryStatistics`, que fornece:

  * 🔢 Quantidade
  * ➕ Soma
  * 📉 Mínimo
  * 📈 Máximo
  * 📊 Média

> ⚠️ Observação: Existe um comentário no código indicando a possibilidade de filtrar apenas transações dos últimos 60 segundos, mas atualmente **todas as transações são consideradas**.

---

## 📂 Estrutura do Projeto

### 📌 Service (`TransacaoService`)

Responsável por gerenciar as transações em memória:

* Utiliza `ConcurrentLinkedQueue` para garantir segurança em ambientes concorrentes

#### Métodos:

* `addTransacao(Transacao transacao)`

  * Adiciona uma nova transação

* `clearTransacoes()`

  * Remove todas as transações

* `getStatistics()`

  * Retorna estatísticas das transações

---

### 🌐 Controller (`TransacaoController`)

Responsável pelos endpoints da API:

---

#### ➕ Criar transação

```
POST /transacao
```

**Body:**

```json
{
  "valor": 100.50,
  "dataHora": "2026-03-18T19:00:00Z"
}
```

**Respostas:**

* `201 Created` → Transação registrada com sucesso
* `422 Unprocessable Entity` → Dados inválidos

---

#### ❌ Limpar transações

```
DELETE /transacao
```

**Resposta:**

* `200 OK`

---

## 🔒 Validações

* Uso de `@Valid` para validação do request
* Regras de negócio aplicadas diretamente no controller

---

## ⚙️ Armazenamento

* Os dados são armazenados **em memória**
* Não há persistência em banco de dados
* Ideal para testes, desafios técnicos ou aplicações simples

---

## 🛠️ Tecnologias Utilizadas

* Java 21
* Spring Boot
* Jakarta Validation
* Concurrent Collections (Thread-safe)

---

## 📌 Exemplo de Uso

1. Envie uma transação via POST
2. Consulte estatísticas (caso implemente o endpoint)
3. Limpe os dados quando necessário

---

## 👨‍💻 Autor

Projeto desenvolvido para fins de estudo e prática com APIs REST, concorrência e manipulação de dados em memória com Spring Boot.
