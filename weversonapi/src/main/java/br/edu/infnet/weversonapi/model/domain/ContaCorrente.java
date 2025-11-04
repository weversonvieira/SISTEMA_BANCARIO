package br.edu.infnet.weversonapi.model.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ContaCorrente extends Conta {

    private double limite;
    private double taxaManutencao;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    @JsonBackReference
    protected Cliente cliente;


    public ContaCorrente() {

    }

    @Override
    public boolean sacar(double valor) {
        if (valor <= saldo + limite) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void descontarTaxa() {
        saldo -= taxaManutencao;
    }

    // Getters e setters
    public double getLimite() {
        return limite;
    }

    public double getTaxaManutencao() {
        return taxaManutencao;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public void setTaxaManutencao(double taxaManutencao) {
        this.taxaManutencao = taxaManutencao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "ContaCorrente{" +
                "numero='" + numero + '\'' +
                ", saldo=" + saldo +
                ", limite=" + limite +
                ", taxaManutencao=" + taxaManutencao +
                '}';
    }

}
