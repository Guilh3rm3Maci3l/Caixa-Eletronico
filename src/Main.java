import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("12345", 1000.0);
        ContaBancaria conta2 = new ContaBancaria("67890", 500.0);
        CaixaBancario caixa = new CaixaBancario();
        boolean v = true;

        String menu = """
                CAIXA ELETRÔNICO
                
                1 - Depositar
                2 - Sacar
                3 - Transferir
                4 - Ver saldos
                0 - Sair
                """;

        int opcao;

        do {
            String entrada = JOptionPane.showInputDialog(menu);
            if (entrada == null) break;  // cancelado
            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opção inválida.");
                continue;
            }

            switch (opcao) {
                case 1 -> {
                    ContaBancaria conta = escolherConta("Escolha a conta para depósito:", conta1, conta2);
                    double valor = lerValor("Digite o valor para depósito:");
                    if (valor >= 0) {
                        caixa.realizarDeposito(conta, valor);
                    }
                }
                case 2 -> {
                    ContaBancaria conta = escolherConta("Escolha a conta para saque:", conta1, conta2);
                    double valor = lerValor("Digite o valor para saque:");
                    if (valor >= 0) {
                        caixa.realizarSaque(conta, valor);
                    }
                }
                case 3 -> {
                    ContaBancaria origem = escolherConta("Escolha a conta de origem:", conta1, conta2);
                    ContaBancaria destino = escolherConta("Escolha a conta de destino:", conta1, conta2);

                    if (origem == destino) {
                        JOptionPane.showMessageDialog(null, "As contas devem ser diferentes.");
                        break;
                    }

                    double valor = lerValor("Digite o valor para transferência:");
                    if (valor >= 0) {
                        caixa.realizarTransferencia(origem, destino, valor);
                    }
                }
                case 4 -> {
                    String saldo = String.format("""
                            Saldo da Conta 1: %.2f
                            Saldo da Conta 2: %.2f
                            """, conta1.getSaldo(), conta2.getSaldo());
                    JOptionPane.showMessageDialog(null, saldo);
                }
                case 0 -> {
                    JOptionPane.showMessageDialog(null, "Encerrando o sistema.");
                    v = false;
                }

                default -> JOptionPane.showMessageDialog(null, "Opção inválida.");
            }

        } while (v == true);
    }

    private static ContaBancaria escolherConta(String mensagem, ContaBancaria c1, ContaBancaria c2) {
        String[] opcoes = {"Conta 1", "Conta 2"};
        int escolha = JOptionPane.showOptionDialog(
                null, mensagem, "Escolha de conta",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, opcoes, opcoes[0]);

        return escolha == 1 ? c2 : c1;
    }

    private static double lerValor(String mensagem) {
        String entrada = JOptionPane.showInputDialog(mensagem);
        if (entrada == null) return -1;
        try {
            double valor = Double.parseDouble(entrada);
            if (valor <= 0) {
                JOptionPane.showMessageDialog(null, "Valor inválido.");
                return -1;
            }
            return valor;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valor inválido.");
            return -1;
        }
    }
}
