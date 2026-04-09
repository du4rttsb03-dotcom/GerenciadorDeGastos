# 💰 Gerenciador de Gastos Pessoais

Aplicação de linha de comando (terminal) desenvolvida em Java para registrar e controlar gastos pessoais. Projeto criado com foco em boas práticas de orientação a objetos, validação de entradas e tratamento de exceções.

---

## 📋 Funcionalidades

- Registrar um novo gasto (nome, valor e categoria)
- Listar todos os gastos cadastrados
- Consultar o total gasto
- Consultar o maior gasto registrado
- Deletar um gasto pelo ID
- Validação de entradas com mensagens de erro amigáveis

---

## 🛠️ Tecnologias utilizadas

- Java 17+
- Orientação a objetos (classes, encapsulamento, enum)
- Coleções (`ArrayList`)
- Tratamento de exceções (`try/catch`)
- `Scanner` para entrada de dados no terminal

---

## 📁 Estrutura do projeto

```
src/
├── Main.java                 # Menu principal e interação com o usuário
├── Gasto.java                # Classe que representa um gasto
├── GerenciadorDeGastos.java  # Lógica de negócio (adicionar, calcular, deletar)
└── Categoria.java            # Enum com as categorias disponíveis
```

---

## ▶️ Como executar

**Pré-requisito:** ter o [Java JDK](https://www.oracle.com/java/technologies/downloads/) instalado na máquina.

```bash
# 1. Clone o repositório
git clone https://github.com/seu-usuario/gerenciador-de-gastos.git

# 2. Entre na pasta do projeto
cd gerenciador-de-gastos

# 3. Compile os arquivos
javac src/*.java -d out/

# 4. Execute o programa
java -cp out/ Main
```

---

## 🖥️ Exemplo de uso

```
Gerenciador de gastos:
Entre com uma das seguintes opções
1 : Registrar gasto
2 : Consultar o total de gastos
3 : Consulta o maior gasto
4 : Consultar lista de gastos
5 : Deletar gasto
0 : Sair

Digite o nome do gasto: Conta de luz
Digite o valor do gasto: 150.00
Digite a categoria do gasto: CONTAS, ALIMENTO, UTILIDADES
CONTAS
Gasto registrado:
 | Id: 1 | Nome do gasto: Conta de luz | Valor: R$ 150,00 | Categoria: CONTAS |
```

---

## 📌 Conceitos aplicados

| Conceito             | Onde foi aplicado                            |
| -------------------- | -------------------------------------------- |
| Classes e objetos    | `Gasto`, `GerenciadorDeGastos`               |
| Encapsulamento       | Atributos privados com getters/setters       |
| Enum                 | `Categoria` (CONTAS, ALIMENTO, UTILIDADES)   |
| ArrayList            | Lista de gastos no gerenciador               |
| try/catch            | Validação de entradas no menu e no cadastro  |
| StringBuilder        | Formatação da listagem de gastos             |
| ID auto-incrementado | Atributo `static contador` na classe `Gasto` |

---

## 👨‍💻 Autor

Feito por **[Gabriel Duarte]** — em desenvolvimento contínuo.  
[![LinkedIn](https://img.shields.io/badge/LinkedIn-blue?style=flat&logo=linkedin)](https://www.linkedin.com/in/gabriel-duarte-754a263a7/)
