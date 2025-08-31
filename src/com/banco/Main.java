package com.banco;

public class Main {
    public static void main(String[] args) {
        Cliente usuario = new Cliente();
        usuario.setNome("Usuário");

        Conta cc = new ContaCorrente(usuario);
        Conta poupanca = new ContaPoupanca(usuario);

        // Conta Corrente
        System.out.println("--- Operações na Conta Corrente ---");
        cc.depositar(200);
        cc.imprimirExtrato();
        cc.sacar(10);
        cc.imprimirExtrato();

        // Conta Poupança
        System.out.println("\n--- Operações na Conta Poupança ---");
        poupanca.depositar(500);
        poupanca.imprimirExtrato();
        ((ContaPoupanca) poupanca).renderJuros(0.05);
        poupanca.imprimirExtrato();

        // Transferência e validação
        System.out.println("\n--- Transferência entre Contas ---");
        poupanca.transferir(50, cc);
        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        System.out.println("\n--- Tentando sacar mais que o saldo ---");
        cc.sacar(500);

        // Classe Banco
        System.out.println("\n--- Gerenciamento de Contas no Banco ---");
        Banco banco = new Banco("Digital DIO");
        banco.adicionarConta(cc);
        banco.adicionarConta(poupanca);
        banco.imprimirContas();
    }
}