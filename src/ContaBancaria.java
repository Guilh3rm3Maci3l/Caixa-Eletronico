import javax.swing.*;

public class ContaBancaria {
    private String numeroConta;
    private double saldo;

    public ContaBancaria(String numeroConta, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            JOptionPane.showMessageDialog(null, "Valor inválido para saque.");
            return false;
        }
        if (valor > saldo) {
            JOptionPane.showMessageDialog(null, "Saldo insuficiente.");
            return false;
        }
        saldo -= valor;
        return true;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            JOptionPane.showMessageDialog(null, "Valor inválido para depósito.");
            return;
        }
        saldo += valor;
    }

    public boolean transferir(ContaBancaria destino, double valor) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }
}
