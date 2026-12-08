# Exercícios de Fixação — Data e Hora em Java (Seção 11)

Lista complementar de **8 exercícios práticos** criada no molde do curso *Java e Orientação a Objetos* (Prof. Dr. Nélio Alves), cobrindo toda a **Seção 11 — Tópicos especiais em Java: Data e Hora** (`java.time` e API legada `Date`/`Calendar`).

📄 **Baixe a apostila completa em PDF (com enunciados detalhados, exemplos de entrada/saída e links de correção):**
- [exercicios-de-fixacao-data-hora.pdf](exercicios-de-fixacao-data-hora.pdf)

---

## Lista de Exercícios e Correções

| # | Problema | Nível | Principais Conceitos | Correção |
| :-: | :--- | :--- | :--- | :--- |
| 1 | `leitura_formatacao` | Básico | `LocalDate`, `LocalDateTime`, `DateTimeFormatter`, ISO 8601 e extração de campos | [leitura_formatacao.java](java/leitura_formatacao.java) |
| 2 | `fusos_horarios` | Básico / Intermediário | `Instant`, UTC, `ZoneId` e conversão global → local | [fusos_horarios.java](java/fusos_horarios.java) |
| 3 | `calculo_prazos` | Intermediário | Imutabilidade e soma de horas, dias e anos (`plusHours`, `plusDays`, `plusYears`) | [calculo_prazos.java](java/calculo_prazos.java) |
| 4 | `estacionamento` | Intermediário | `Duration.between`, cálculo de horas/minutos e regra condicional com arredondamento | [estacionamento.java](java/estacionamento.java) |
| 5 | `ponto_eletronico` | Intermediário | Múltiplas durações, soma de turnos, almoço e saldo de horas extras / débito | [ponto_eletronico.java](java/ponto_eletronico.java) |
| 6 | `gerador_parcelas` | Intermediário / Avançado | POO (`Parcela`), `List`, `plusMonths`, `isAfter` e cálculo de multa por atraso | [gerador_parcelas.java](java/gerador_parcelas.java) |
| 7 | `controle_validade` | Avançado | POO (`Produto`), `List`, `plusDays`, `ChronoUnit.DAYS` e classificação de estoque | [controle_validade.java](java/controle_validade.java) |
| 8 | `sistema_legado_date` | Bônus (Legado) | `java.util.Date`, `SimpleDateFormat` e `Calendar` | [sistema_legado_date.java](java/sistema_legado_date.java) |

---

> **Dica de estudo:** Tente resolver cada problema lendo primeiro apenas o enunciado e os exemplos no PDF. Abra a correção somente depois de testar a sua própria solução!
