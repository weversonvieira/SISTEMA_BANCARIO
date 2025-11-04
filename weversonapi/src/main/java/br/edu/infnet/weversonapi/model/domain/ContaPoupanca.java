package br.edu.infnet.weversonapi.model.domain;

import jakarta.persistence.Entity;

@Entity
public class ContaPoupanca extends Conta {
    private double taxaRendimento; // Ex: 0.005 = 0,5% ao mês

    public ContaPoupanca(String numero, String titular, double saldoInicial, double taxaRendimento) {
        this.numero = numero;
        this.saldo = saldoInicial;
        this.taxaRendimento = taxaRendimento;
    }

    public ContaPoupanca() {

    }

    public void aplicarRendimento() {
        saldo += saldo * taxaRendimento;
    }

    // Getter e setter
    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    @Override
    public String toString() {
        return "ContaPoupanca{" +
                "numero='" + numero + '\'' +
                ", saldo=" + saldo +
                ", taxaRendimento=" + taxaRendimento +
                '}';
    }
}
