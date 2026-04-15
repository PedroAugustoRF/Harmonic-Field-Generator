# 🎼 Gerador De Campo Harmonico Maior

Aplicação em Java para identificação e geração do **Campo Harmônico Maior** a partir de uma nota tônica, unindo conceitos de teoria musical com estruturas de dados avançadas.

---

## 🚀 Funcionalidades

* 🎹 **Mapeamento de Notas:** Identifica todas as 12 notas da escala cromática (incluindo sustenidos).
* 🔢 **Cálculo de Intervalos:** Aplica a regra de tons e semitons para definir as notas que compõem o campo harmônico.
* 📝 **Classificação Automática:** Atribui a qualidade correta para cada grau (Maior, Menor ou Diminuto).
* 🖥️ **Exibição em Lista:** Apresenta o resultado final de forma clara e sequencial no console.

---

## 🛠️ Tecnologias utilizadas

* Java
* **LinkedHashMap:** Para associar notas a índices numéricos mantendo a ordem de inserção.
* **Arrays.asList:** Para inicialização rápida da escala cromática.
* **ForEach & Method Reference:** Para iteração e exibição elegante dos resultados.
* **Programação Orientada a Objetos (POO):** Divisão clara entre lógica de negócio e interface de usuário.

---

## 📂 Estrutura do Projeto

O sistema é composto pelas seguintes classes:

* `Harmonic.java`: Classe principal com o método `main`, responsável pela interação com o usuário.
* `CampoHarmonico.java`: Classe de entidade que contém o mapa de notas, a lógica dos intervalos e o método de processamento.

---

## ▶️ Como executar

1. Clone o repositório:

```bash
git clone https://github.com/seu-usuario/GeradorDeCampoHarmonico.git
```

2. Compile os arquivos via terminal ou abra em uma IDE:

```bash
javac application/Harmonic.java model/entities/CampoHarmonico.java
```

3. Execute a aplicação:

```bash
java application.Harmonic
```

4. Informe a nota tônica desejada quando solicitado (ex: `C`, `G#`, `F`).

---

## 🧠 Conceitos aplicados

* **Manipulação de Coleções:** Uso de `Map<String, Integer>` para busca rápida de índices de notas.
* **Lógica de Escalas:** Implementação da fórmula do campo harmônico maior ($0, 2, 4, 5, 7, 9, 11$).
* **Tratamento de Strings:** Conversão automática para maiúsculas (`toUpperCase()`) para evitar erros de entrada.
* **Iteração Dinâmica:** Preenchimento de listas baseado em vetores de intervalos e tipos de acordes.

---

## 📈 Exemplo de uso

Entrada:

```text
Digite uma nota: D
```

Saída:

```text
D
Em
F#m
G
A
Bm
C#dim
```

---

## 🔧 Possíveis melhorias

* Suporte para campos harmônicos menores (Natural, Harmônico e Melódico).
* Implementação de suporte para bemóis (♭).
* Adição de acordes com sétima (tétrades).
* Tratamento de erros para entradas que não correspondam a notas válidas.

---

## 👨‍💻 Autor

Pedro Augusto Ribeiro Ferreira
