package com.banco;

import java.util.List;
import java.util.ArrayList;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        this.contas.add(conta);
    }

    public void imprimirContas() {
        System.out.println("=== Contas do " + this.nome + " ===");
        for (Conta conta : contas) {
            conta.imprimirExtrato();
            System.out.println("--------------------");
        }
    }
}
