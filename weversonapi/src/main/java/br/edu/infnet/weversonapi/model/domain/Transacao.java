package br.edu.infnet.weversonapi.model.domain;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

import java.time.LocalDateTime;

@Entity
public class Transacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private double valor;
    private LocalDateTime data;
    private String tipo; // "TRANSFERENCIA", "DEPOSITO", etc.

    @ManyToOne
    @JoinColumn(name = "conta_origem_id")
    private ContaCorrente contaOrigem;

    @ManyToOne
    @JoinColumn(name = "conta_destino_id")
    private ContaCorrente contaDestino;

    // Construtor padrão
    public Transacao() {}

    public Transacao(ContaCorrente origem, ContaCorrente destino, double valor, String tipo) {
        this.contaOrigem = origem;
        this.contaDestino = destino;
        this.valor = valor;
        this.tipo = tipo;
        this.data = LocalDateTime.now();
    }


    public Transacao( ContaCorrente destino, double valor, String tipo) {
        this.contaDestino = destino;
        this.valor = valor;
        this.tipo = tipo;
        this.data = LocalDateTime.now();
    }

    // Getters e setters
    public Integer getId() { return id; }
    public double getValor() { return valor; }
    public LocalDateTime getData() { return data; }
    public String getTipo() { return tipo; }
    public Conta getContaOrigem() { return contaOrigem; }
    public Conta getContaDestino() { return contaDestino; }
}
