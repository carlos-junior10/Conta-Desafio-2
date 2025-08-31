package com.banco;

public class ContaCorrente extends Conta {

    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }


    @Override
    public void sacar(double valor) {
        double valorComTaxa = valor * 1.10;
        if (this.saldo < valorComTaxa) {
            System.out.println("Erro: Saldo insuficiente para sacar com a taxa.");
        } else {
            this.saldo -= valorComTaxa;
            System.out.println("Saque de R$" + valor + " realizado. Taxa de 10% aplicada.");
        }
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Corrente ===");
        super.imprimirInfosComuns();
    }
}