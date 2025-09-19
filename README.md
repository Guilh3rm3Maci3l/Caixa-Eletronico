# 💰 Caixa Eletrônico em Java

Simulação de um caixa eletrônico com interface gráfica usando `JOptionPane` (Java Swing).  
O sistema permite ao usuário realizar operações bancárias básicas entre duas contas pré-definidas.

---

## ✨ Funcionalidades

- ✅ Depósito em conta
- ✅ Saque com verificação de saldo
- ✅ Transferência entre contas com validações
- ✅ Consulta de saldos atualizados
- ✅ Interface gráfica simples via `JOptionPane`
- ✅ Validação de entrada do usuário

---

## 📁 Estrutura do Projeto

- `Main.java` — Interface com o usuário via janelas (`JOptionPane`)
- `ContaBancaria.java` — Classe para contas bancárias com métodos de saque, depósito e transferência
- `CaixaBancario.java` — Intermediário para realizar as operações bancárias com mensagens

---

## 🛠️ Tecnologias Utilizadas

- Java SE
- `javax.swing.JOptionPane` (interface gráfica leve)

---

## ▶️ Como Executar

1. Compile os arquivos Java:

```bash
javac Main.java ContaBancaria.java CaixaBancario.java
