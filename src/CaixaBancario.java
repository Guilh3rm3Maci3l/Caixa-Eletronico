import javax.swing.*;

public class CaixaBancario {
    public void realizarDeposito(ContaBancaria conta, double valor) {
        conta.depositar(valor);
        JOptionPane.showMessageDialog(null, "Depósito realizado com sucesso.");
    }

    public void realizarSaque(ContaBancaria conta, double valor) {
        boolean sucesso = conta.sacar(valor);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Saque realizado com sucesso.");
        }
    }

    public void realizarTransferencia(ContaBancaria origem, ContaBancaria destino, double valor) {
        boolean sucesso = origem.transferir(destino, valor);
        if (sucesso) {
            JOptionPane.showMessageDialog(null, "Transferência realizada com sucesso.");
        }
    }
}
