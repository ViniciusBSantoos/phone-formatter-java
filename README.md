# 📞 Formatador de números de telefone

Projeto desenvolvido em **Java** para validar e formatar números de telefone brasileiros.

O sistema é capaz de identificar automaticamente se o número informado é um **telefone fixo** ou **celular**, corrigindo máscaras incorretas, removendo caracteres desnecessários e validando a quantidade de dígitos informados.

Este projeto foi desenvolvido com foco na prática de **Programação Orientada a Objetos (POO)**, manipulação de Strings e validação de dados.

---

## 🚀 Funcionalidades

- ✅ Identificar telefone fixo ou celular;
- ✅ Formatar números automaticamente;
- ✅ Corrigir máscaras incorretas;
- ✅ Remover caracteres desnecessários;
- ✅ Aceitar números com ou sem DDD;
- ✅ Informar quando a entrada é inválida;
- ✅ Interface simples via terminal;
- ✅ Permitir várias consultas sem reiniciar o programa.

---

## 📋 Formatos aceitos

### Telefone Fixo

Sem DDD

```
34567890
```

Resultado

```
3456-7890
```

Com DDD

```
1134567890
```

Resultado

```
(11)3456-7890
```

---

### Celular

Sem DDD

```
987654321
```

Resultado

```
98765-4321
```

Com DDD

```
11987654321
```

Resultado

```
(11)98765-4321
```

---

## 💻 Exemplos de execução

### Entrada

```
11987654321
```

### Saída

```
Tipo: Celular

Número:
(11)98765-4321
```

---

### Entrada

```
11abc987654321
```

### Saída

```
Tipo: Celular

Número:
(11)98765-4321
```

---

### Entrada

```
1134567890
```

### Saída

```
Tipo: Telefone Fixo

Número:
(11)3456-7890
```

---

### Entrada

```
123
```

### Saída

```
Entrada inválida.
```

---

## 🛠 Tecnologias utilizadas

- Java
- Programação Orientada a Objetos (POO)
- Scanner
- Strings
- Regex (`replaceAll`)
- Métodos
- Estruturas condicionais (`if / else`)
- Estruturas de repetição (`while`)

---

## 📚 Conceitos praticados

Durante o desenvolvimento deste projeto foram aplicados os seguintes conceitos:

- Manipulação de Strings;
- Expressões Regulares (Regex);
- Método `replaceAll()`;
- Método `substring()`;
- Método `length()`;
- Estruturas condicionais;
- Estruturas de repetição;
- Criação de classes;
- Criação de métodos;
- Instanciação de objetos;
- Programação Orientada a Objetos (POO);
- Separação de responsabilidades entre classes.

---

## 📂 Estrutura do projeto

```text
phone-number-formatter/
│
├── src/
│   ├── Main.java
│   └── FormatadorTelefone.java
│
└── README.md
```

### Main.java

Responsável por:

- Exibir o menu;
- Ler os dados informados pelo usuário;
- Chamar os métodos da classe `FormatadorTelefone`;
- Exibir o resultado;
- Permitir novas consultas até que o usuário escolha sair.

---

### FormatadorTelefone.java

Responsável por:

- Remover caracteres desnecessários;
- Validar a quantidade de dígitos;
- Identificar o tipo de telefone;
- Corrigir a formatação;
- Retornar o número formatado.

---

## ▶️ Como executar

1. Clone este repositório.

2. Compile os arquivos Java:

```bash
javac *.java
```

3. Execute o programa:

```bash
java Main
```

4. Digite um número de telefone.

5. O sistema identificará automaticamente o tipo do telefone e exibirá a formatação correta.

---

## 🎯 Melhorias futuras

- Validar DDDs existentes no Brasil;
- Validar operadoras de celular;
- Permitir telefones internacionais;
- Utilizar Expressões Regulares (`Pattern` e `Matcher`);
- Criar interface gráfica utilizando Swing;
- Transformar o projeto em uma API utilizando Spring Boot;
- Implementar testes unitários com JUnit.

---

## 👨‍💻 Autor

**Vinicius Batista Santos**

Projeto desenvolvido para praticar lógica de programação, manipulação de Strings, validação de dados e Programação Orientada a Objetos (POO), contribuindo para a construção do meu portfólio em Java.
