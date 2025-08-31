package com.banco;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
    }

    // Nova funcionalidade: render juros
    public void renderJuros(double taxa) {
        double rendimento = this.saldo * taxa;
        this.saldo += rendimento;
        System.out.println(String.format("Juros de %.2f%% aplicados. Novo saldo: %.2f", taxa * 100, this.saldo));
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        super.imprimirInfosComuns();
    }
}
